package com.ginicoin.message.impl;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.MessageType;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetTransactionMessage extends NetworkMessage {

	private final Logger logger = LogManager.getLogger();

	private P2PNetworkNode senderNode = null;
	private String transactionId;

	public GetTransactionMessage(String messageId, SocketAddress socketAddress,
			MessageType messageType, Integer hopCount, P2PNetworkNode senderNode,
			String transactionId) {
		super(messageId, socketAddress, messageType, hopCount);
		this.senderNode = senderNode;
		this.transactionId = transactionId;
	}

	public Optional<P2PNetworkNode> getSenderNode() {
		return Optional.of(senderNode);
	}

	public String getTransactionId() {
		return transactionId;
	}

	@Override
	public String getMessageInNetworkFormat() {
		return getMessageId() + "!" + getHopCount() + MESSAGE_SEPARATOR + MessageType.GT
				+ MESSAGE_SEPARATOR + getSenderNode().get() + MESSAGE_SEPARATOR
				+ getTransactionId();
	}

}
