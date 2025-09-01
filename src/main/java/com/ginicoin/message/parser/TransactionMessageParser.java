package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.TransactionMessage;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TransactionMessageParser extends AbstractMessageParser {
	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens) {
		if (messageTokens.length < 7) {
			logger.error("FAILED: Transaction message less than 7");
			return Optional.empty();
		}

		String transactionId = messageTokens[3];
		String from = messageTokens[4];
		String to = messageTokens[5];
		Optional<Integer> amount = Optional.empty();
		try {
			amount = Optional.of(Integer.parseInt(messageTokens[6]));
		} catch (Exception e) {

		}

		if (StringUtils.isAnyBlank(transactionId, from, to) || amount.isEmpty()) {
			logger.error("FAILED: Transaction {} {} {} {}", transactionId, from, to, amount);
			return Optional.empty();
		}

		TransactionMessage transactionMessage = new TransactionMessage(messageId, clientAddress,
				messageType, hopCount - 1, transactionId, from, to, amount.get());


		return Optional.of(transactionMessage);
	}

}
