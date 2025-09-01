package com.ginicoin.message;

import static com.ginicoin.message.MessageProcessingStatus.DUPLICATE;
import static com.ginicoin.message.MessageProcessingStatus.ERROR;
import static com.ginicoin.message.MessageProcessingStatus.OK;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;
import com.ginicoin.GiniApplication;
import com.ginicoin.message.handler.NetworkMessageHandler;
import com.ginicoin.message.parser.ParserManager;
import com.ginicoin.message.parser.impl.ParserManagerImpl;
import com.ginicoin.p2pnetwork.NetworkNode;
import com.ginicoin.p2pnetwork.impl.NetworkMessageBroadcaster;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetworkMessageManager {
	private final Logger logger = LogManager.getLogger();

	private final ExecutorService messageHandlerExecutor = Executors.newWorkStealingPool();
	private final ExecutorService messageBroadcastExecutor = Executors.newWorkStealingPool();

	// TODO: this should be a self cleaning map. This could fill up pretty fast, see
	// how this can be optimized for performance
	private final List<String> receivedMessages = new ArrayList<>();
	private final Set<NetworkNode> peerNodes = new HashSet<>();

	public NetworkMessageManager() {
		// TODO; this code is only for testing. Clean up later
		IntStream.range(8799, 8800).forEach(i -> {
			peerNodes
					.add(new P2PNetworkNode("" + i, "" + i, new InetSocketAddress("localhost", i)));
		});
	}

	public MessageProcessingStatus messageRecieved(final SocketAddress clientAddress,
			final String messageAsString) {
		return parseAndHandleMessage(clientAddress, messageAsString);
	}

	private MessageProcessingStatus parseAndHandleMessage(final SocketAddress clientAddress,
			final String messageAsString) {
		logger.info("Received message:{}", messageAsString);

		// Parse the message
		ParserManager parserManager = new ParserManagerImpl();
		Optional<GiniMessage> messageOptional = parserManager.parseMessage(messageAsString, clientAddress);

		// No message or cannot be parsed, ignore the message
		if (messageOptional.isEmpty()) {
			logger.error("{}: Parsed message is empty or invalid", ERROR);
			return ERROR;
		}

		GiniMessage message = messageOptional.get();
		String messageId = message.getMessageId();
		// Check if we have processed this message already in the recent past
		if (receivedMessages.contains(messageId)) {
			// Already processed message...ignore.
			logger.info("{}: Already processed message {}", DUPLICATE, messageId);
			return DUPLICATE;
		}

		receivedMessages.add(messageId);

		// process the message. Find a message handler for this message
		NetworkMessageHandler messageHandler = NetworkMessageHandler.getMessageHandler(message);
		if (messageHandler == null) {
			logger.info("{}: No message handler for type: {}", ERROR, message.getMessageType());
			return ERROR;
		}
		// submit message to be handled/processed
		messageHandlerExecutor.submit(messageHandler);
		if (message.getSenderNode().isPresent()) {
			addToPeerNodes(message.getSenderNode().get());
		}
		// broadcast the message if needed.
		broadcastMessage(message);

		return OK;
	}

	private Optional<String> parseMessageId(String dataAsString) {
		if (StringUtils.isBlank(dataAsString)) {
			return Optional.empty();
		}
		String msgId = StringUtils.substringBefore(dataAsString, "!");
		return Optional.ofNullable(msgId);
	}

	private void addToPeerNodes(P2PNetworkNode networkNode) {
		logger.info("Adding peer node: {}", networkNode);
		peerNodes.add(networkNode);
	}

	public void broadcastMessage(final GiniMessage message) {
		// Check the hop count in the message
		if (message.getHopCount() <= 0) {
			logger.debug("Message hopcount is less than 0. Skipping the broadcast of the message.");
			return;
		}

		final List<NetworkNode> goodNodes = peerNodes.stream().filter(n -> {
			// TODO: remove this. checks the port instead of the IP address for testing only
			// Change this check against the clients address (Consider the case when two
			// nodes could be and are running on same IP address or behind the same
			// firewall)
			if (n.getSocketAddress().getPort() != GiniApplication.port) {
				return true;
			}
			return false;
		}).filter(n -> {
			// Donot propagate the message again to the sender of the message
			if (message.getSenderNode().isPresent()) {
				if (message.getSenderNode().get().equals(n)) {
					return false;
				}
			}
			return true;
		}).toList();

		if (!goodNodes.isEmpty()) {
			receivedMessages.add(message.getMessageId());
			logger.info("Scheduling for broadcast: message: {} to {}",
					message.getMessageInNetworkFormat(), goodNodes);
			messageBroadcastExecutor.submit(new NetworkMessageBroadcaster(message, goodNodes));
		}
	}

	public Set<NetworkNode> getPeerNodes() {
		return peerNodes;
	}
}
