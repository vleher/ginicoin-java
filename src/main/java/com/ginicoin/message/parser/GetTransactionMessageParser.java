package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.GetTransactionMessage;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetTransactionMessageParser extends AbstractMessageParser {
	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens) {

		if (messageTokens.length < 5) {
			return Optional.empty();
		}

		Optional<P2PNetworkNode> senderAddress = parseNetworkNode(messageTokens[3]);
		if (senderAddress.isEmpty()) {
			logger.error("Sender Address is empty");
			return Optional.empty();
		}

		final GetTransactionMessage getTransactionMessage = new GetTransactionMessage(messageId,
				clientAddress, messageType, hopCount - 1, senderAddress.get(), messageTokens[4]);
		return Optional.of(getTransactionMessage);
	}

}
