package com.ginicoin.message.impl;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.ginicoin.message.MessageType;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;

public class BlockMessage extends NetworkMessage {



	private List<String> transactions = new ArrayList<>();
	private String prevBlockId;
	private String prevBlockHash;
	private String blockHash;

	public BlockMessage(String messageId, SocketAddress socketAddress, MessageType messageType,
			Integer hopCount, List<String> transactions, String prevBlockId, String prevBlockHash,
			String blockHash) {
		super(messageId, socketAddress, messageType, hopCount);
		this.transactions = transactions;
		this.prevBlockId = prevBlockId;
		this.prevBlockHash = prevBlockHash;
		this.blockHash = blockHash;
	}

	@Override
	public String getMessageInNetworkFormat() {

		return null;
	}

	public List<String> getTransactions() {
		return transactions;
	}

	public String getPrevBlockId() {
		return prevBlockId;
	}

	public String getPrevBlockHash() {
		return prevBlockHash;
	}

	public String getBlockHash() {
		return blockHash;
	}

	@Override
	public Optional<P2PNetworkNode> getSenderNode() {
		return Optional.empty();
	}

}
