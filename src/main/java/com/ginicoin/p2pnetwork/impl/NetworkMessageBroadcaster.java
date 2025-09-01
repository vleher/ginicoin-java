package com.ginicoin.p2pnetwork.impl;

import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.List;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.p2pnetwork.NetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetworkMessageBroadcaster implements Runnable {
	private final Logger logger = LogManager.getLogger();

	private GiniMessage message;
	private List<NetworkNode> nodes;

	public NetworkMessageBroadcaster(GiniMessage message, final List<NetworkNode> nodes) {
		this.message = message;
		this.nodes = nodes;
	}

	@Override
	public void run() {
		String messageString = message.getMessageInNetworkFormat();
		logger.info("Broadcasting message:{} to Nodes:{}", messageString, nodes);
		for (NetworkNode node : nodes) {
			sendMessage(node, messageString);
		}
	}

	private boolean sendMessage(final NetworkNode node, final String messageString) {
		try (DatagramChannel channel = DatagramChannel.open()) {
			channel.bind(null);
			final SocketAddress serverAddress = node.getSocketAddress();

			logger.info("Sending message [{}] to address [{}]", messageString, serverAddress);
			final ByteBuffer messageArray = ByteBuffer.wrap(messageString.getBytes());
			channel.send(messageArray, serverAddress);
			messageArray.clear();
			messageArray.flip();
		} catch (final IOException e) {
			logger.error("Error sending message to {}", node, e);
			return false;
		}

		return true;
	}

}
