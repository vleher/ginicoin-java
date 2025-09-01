package com.ginicoin.message.impl;

import java.net.SocketAddress;
import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.MessageType;

public abstract class NetworkMessage implements GiniMessage {
	public static final String MESSAGE_SEPARATOR = "!";

	// Address of the peer from which the message was received
	private final SocketAddress clientAddress;
	private final String messageId;
	private final Integer hopCount;
	private final MessageType messageType;

	public NetworkMessage(final String messageId, final SocketAddress socketAddress,
			MessageType messageType, Integer hopCount) {
		this.messageId = messageId;
		this.clientAddress = socketAddress;
		this.messageType = messageType;
		this.hopCount = hopCount;
	}

	@Override
	public abstract String getMessageInNetworkFormat();

	@Override
	public SocketAddress getClientAddress() {
		return clientAddress;
	}

	@Override
	public String getMessageId() {
		return messageId;
	}

	@Override
	public Integer getHopCount() {
		return hopCount;
	}

	@Override
	public MessageType getMessageType() {
		return messageType;
	}

}
