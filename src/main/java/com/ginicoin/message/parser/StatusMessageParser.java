package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.ginicoin.blockchain.Block;
import com.ginicoin.blockchain.BlockImpl;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.StatusMessage;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StatusMessageParser extends AbstractMessageParser {

	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens) {

		if (messageTokens.length < 5) {
			logger.error("Minimum token should be 5");
			return Optional.empty();
		}

		Optional<P2PNetworkNode> senderNode = parseNetworkNode(messageTokens[3]);
		if (senderNode.isEmpty()) {
			logger.error("Invalid sender address");
			return Optional.empty();
		}

		List<Block> blockList = new ArrayList<>();

		for (int i = 4; i < messageTokens.length; i++) {
			String blockString = messageTokens[i];
			String[] splitBlock = blockString.split(",");
			Block block = new BlockImpl();
			// TODO: populate parsed block data
			blockList.add(block);
		}

		if (blockList.isEmpty()) {
			logger.error("Invalid block ids and hashes");
			return Optional.empty();
		}


		StatusMessage statusMessage = new StatusMessage(messageId, clientAddress, messageType,
				hopCount, senderNode.get(), blockList);


		return Optional.of(statusMessage);
	}

}
