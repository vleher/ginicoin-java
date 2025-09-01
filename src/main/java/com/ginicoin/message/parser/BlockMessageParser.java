package com.ginicoin.message.parser;

import static com.ginicoin.message.MessageProcessingStatus.ERROR;

import java.net.SocketAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.BlockMessage;

public class BlockMessageParser extends AbstractMessageParser {

	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens) {

		if (messageTokens.length < 7) {
			logger.error("{}: block message less than 7", ERROR);
			return Optional.empty();
		}

		String blockId = messageTokens[3];
		String transactionList = messageTokens[4];
		String previousHash = messageTokens[5];
		String blockHash = messageTokens[6];

		if (StringUtils.isAnyBlank(blockId, transactionList, previousHash, blockHash)) {
			logger.error("{}: block message ", ERROR);
			return Optional.empty();
		}

		List<String> transactions = Arrays.asList(transactionList.split(","));

		BlockMessage blockMessage = new BlockMessage(messageId, clientAddress, messageType,
				hopCount - 1, transactions, blockId, previousHash, blockHash);

		return Optional.of(blockMessage);
	}

}
