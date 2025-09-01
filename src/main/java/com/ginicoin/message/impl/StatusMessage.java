package com.ginicoin.message.impl;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.ginicoin.blockchain.Block;
import com.ginicoin.message.MessageType;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StatusMessage extends NetworkMessage {
	private final Logger logger = LogManager.getLogger();

	private P2PNetworkNode senderNode;
	private List<Block> blockList = new ArrayList<>();

	public StatusMessage(String messageId, SocketAddress clientAddress, MessageType messageType,
			Integer hopCount, P2PNetworkNode senderNode, List<Block> blockList) {
		super(messageId, clientAddress, messageType, hopCount);
		this.senderNode = senderNode;
		this.blockList = blockList;
	}

	@Override
	public String getMessageInNetworkFormat() {
		return getMessageId() + MESSAGE_SEPARATOR + getHopCount() + MESSAGE_SEPARATOR
				+ MessageType.ST + MESSAGE_SEPARATOR + getSenderNode().get().getHostname() + ":"
				+ getSenderNode().get().getPort() + MESSAGE_SEPARATOR + "TODO" + MESSAGE_SEPARATOR
				+ "TODO";
	}


	@Override
	public Optional<P2PNetworkNode> getSenderNode() {
		return Optional.of(senderNode);
	}


}
