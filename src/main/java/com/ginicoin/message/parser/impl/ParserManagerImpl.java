package com.ginicoin.message.parser.impl;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.NetworkMessage;
import com.ginicoin.message.parser.MessageParser;
import com.ginicoin.message.parser.ParserManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Parser Manager Implementation that parses every incoming message based on the
 * message type.
 *
 */
public class ParserManagerImpl implements ParserManager {

	private Logger logger = LogManager.getLogger();

	@Override
	public Optional<GiniMessage> parseMessage(String message, SocketAddress clientAddress) {
		if (isNotAValidHeader(message)) {
			return Optional.empty();
		}
		final String[] splitMessage = message.split(NetworkMessage.MESSAGE_SEPARATOR);

		return parseMessage(splitMessage, clientAddress);
	}

	/**
	 * Parse the message.The first three fields of the message are the id, hop count and the message
	 * type.
	 *
	 * @param splitMessage
	 * @param clientAddress
	 * @return
	 */
	public Optional<GiniMessage> parseMessage(String[] splitMessage, SocketAddress clientAddress) {
		Optional<String> messageId = parseMessageId(splitMessage[0]);
		Optional<Integer> hopCount = parseHopCount(splitMessage[1]);
		Optional<MessageType> messageType = parseMessageType(splitMessage[2]);

		if (messageId.isEmpty() || hopCount.isEmpty() || messageType.isEmpty()) {
			logger.error("Header parsing failure: {} {} {}", messageId, hopCount, messageType);
			return Optional.empty();
		}

		// Parse the message string based on the message type. Get a specialized parser based on the message type in the message.
		Optional<MessageParser> messageParser = MessageParser.getMessageParser(messageType.get());
		if (messageParser.isEmpty()) {
			logger.warn("{} has no parser", messageType.get());
			return Optional.empty();
		}
		// Parse and return the message
		return messageParser.get().parseMessage(clientAddress, messageId.get(), hopCount.get(),
				messageType.get(), splitMessage);
	}

	/**
Does some rudementary checks on the string to see if it could be a valid message before attempting to parse the string.
	 */
	private boolean isNotAValidHeader(final String dataAsString) {
		if (StringUtils.isBlank(dataAsString)) {
			return true;
		}
		final String[] splitMessage = dataAsString.split(NetworkMessage.MESSAGE_SEPARATOR);

		// Minimum token length of a message is 4
		if (splitMessage.length < 4) {
			return true;
		}

		return false;
	}

	private Optional<MessageType> parseMessageType(String messageType) {
		if (StringUtils.isBlank(messageType)) {
			return Optional.empty();
		}

		return Optional.of(MessageType.valueOf(messageType));
	}

	private Optional<Integer> parseHopCount(String hopCount) {
		if (hopCount == null || hopCount.isEmpty())
			return Optional.empty();

		try {
			return Optional.of(Integer.parseInt(hopCount));
		} catch (Exception e) {
		}

		return Optional.empty();
	}

	private Optional<String> parseMessageId(final String messageId) {
		if (messageId == null || messageId.isEmpty())
			return Optional.empty();

		return Optional.of(messageId);
	}

}
