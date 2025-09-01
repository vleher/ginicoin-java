package com.ginicoin.message.handler;

import com.ginicoin.message.GiniMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetBlockMessageHandler extends P2PNetworkMessageHandler {

	private Logger logger = LogManager.getLogger();
	private final GiniMessage message;

	public GetBlockMessageHandler(GiniMessage message) {
		this.message = message;
	}

	@Override
	public void run() {
		logger.info("Processing message: {} ", message);


	}

}
