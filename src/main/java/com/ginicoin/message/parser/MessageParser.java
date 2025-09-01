package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;

public interface MessageParser {
	public Optional<GiniMessage> parseMessage(SocketAddress clientAddress, String messageId,
			Integer hopCount, MessageType messageType, String[] messageTokens);


	public static Optional<MessageParser> getMessageParser(MessageType messageType) {
		switch (messageType) {
			case GT:
				return Optional.of(new GetTransactionMessageParser());
			case ST:
				return Optional.of(new StatusMessageParser());
			case GB:
				return Optional.of(new GetBlockMessageParser());
			case TR:
				return Optional.of(new TransactionMessageParser());
			case BL:
				return Optional.of(new BlockMessageParser());
			default:
				break;
		}
		return Optional.empty();
	}

}
