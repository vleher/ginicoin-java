package com.ginicoin.message.handler;

import com.ginicoin.message.GiniMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TransactionMessageHandler extends P2PNetworkMessageHandler {

	private Logger logger = LogManager.getLogger();
	private GiniMessage message;

	public TransactionMessageHandler(GiniMessage message) {
		this.message = message;
	}

	@Override
	public void run() {
		logger.info("Processing transaction message: {}", message);

	}

}
