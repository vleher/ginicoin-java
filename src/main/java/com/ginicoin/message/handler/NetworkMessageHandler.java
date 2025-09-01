package com.ginicoin.message.handler;

import com.ginicoin.message.GiniMessage;

public interface NetworkMessageHandler extends Runnable {

	static NetworkMessageHandler getMessageHandler(final GiniMessage message) {
		switch (message.getMessageType()) {
			case GT:
				return new GetTransactionMessageHandler(message);
			case ST:
				return new StatusMessageHandler(message);
			case GB:
				return new GetBlockMessageHandler(message);
			case TR:
				return new TransactionMessageHandler(message);
			case BL:
				return new BlockMessageHandler(message);
		}
		return null;
	}

}
