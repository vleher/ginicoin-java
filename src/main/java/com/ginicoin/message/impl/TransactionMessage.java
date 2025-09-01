package com.ginicoin.message.impl;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.MessageType;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;

public class TransactionMessage extends NetworkMessage {



	private String transactionId;
	private String fromAccount;
	private String toAccount;
	private Integer amount;


	public TransactionMessage(String messageId, SocketAddress socketAddress,
			MessageType messageType, Integer hopCount, String transactionId, String fromAccount,
			String toAccount, Integer amount) {
		super(messageId, socketAddress, messageType, hopCount);
		this.transactionId = transactionId;
		this.fromAccount = fromAccount;
		this.toAccount = toAccount;
		this.amount = amount;
	}

	@Override
	public String getMessageInNetworkFormat() {
		return null;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public String getFromAccount() {
		return fromAccount;
	}

	public String getToAccount() {
		return toAccount;
	}

	public Integer getAmount() {
		return amount;
	}

	@Override
	public Optional<P2PNetworkNode> getSenderNode() {
		return Optional.empty();
	}

}
