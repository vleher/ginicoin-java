package com.ginicoin.blockchain;

import java.util.List;

public class BlockImpl implements Block {
	private String blockId;
	private String prevBlockHash;
	private String blockHash;
	private List<Transaction> transactions;

	public String getBlockId() {
		return blockId;
	}

	public String getPrevBlockHash() {
		return prevBlockHash;
	}

	public String getBlockHash() {
		return blockHash;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}



}
