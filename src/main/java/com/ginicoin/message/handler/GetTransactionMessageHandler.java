package com.ginicoin.message.handler;

import com.ginicoin.message.GiniMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetTransactionMessageHandler extends P2PNetworkMessageHandler {

	private Logger logger = LogManager.getLogger();
	private final GiniMessage message;

	public GetTransactionMessageHandler(GiniMessage message) {
		this.message = message;
	}

	@Override
	public void run() {
		handle(message);
	}

	public boolean handle(GiniMessage message) {
		logger.info("Processing message: {}", message);



		return true;
	}

}
