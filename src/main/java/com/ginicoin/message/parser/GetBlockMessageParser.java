package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.GetBlockMessage;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetBlockMessageParser extends AbstractMessageParser {
	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens) {
		logger.info("Received the get block message: {}", messageId);
		if (messageTokens.length < 5) {
			logger.error("GetBlock message tokens are less than 5");
			return Optional.empty();
		}
		Optional<P2PNetworkNode> senderAddress = parseNetworkNode(messageTokens[3]);
		if (senderAddress.isEmpty() || messageTokens[4].isEmpty()) {
			logger.error("Empty Sender: {} blockId: {}", senderAddress, messageTokens[4]);
			return Optional.empty();
		}

		// Parse the block id
		String requestedBlockId = messageTokens[4];
		GetBlockMessage getBlockMessage = new GetBlockMessage(messageId, clientAddress, messageType,
				hopCount - 1, requestedBlockId, senderAddress.get());

		return Optional.of(getBlockMessage);
	}

}
