package com.ginicoin.message.impl;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.MessageType;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetBlockMessage extends NetworkMessage {
	private final static Logger logger = LogManager.getLogger();

	private String blockId;
	private P2PNetworkNode senderNode;

	public GetBlockMessage(String messageId, SocketAddress socketAddress, MessageType messageType,
			Integer hopCount, String blockId, P2PNetworkNode senderAddress) {
		super(messageId, socketAddress, messageType, hopCount);
		this.blockId = blockId;
		this.senderNode = senderAddress;
	}


	public String getBlockId() {
		return blockId;
	}

	public Optional<P2PNetworkNode> getSenderNode() {
		return Optional.of(senderNode);
	}

	@Override
	public String getMessageInNetworkFormat() {
		return getMessageId() + MESSAGE_SEPARATOR + MessageType.GB + MESSAGE_SEPARATOR
				+ getSenderNode().get() + MESSAGE_SEPARATOR + getBlockId();
	}
}
