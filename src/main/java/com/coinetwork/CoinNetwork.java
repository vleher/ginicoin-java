package com.coinetwork;

import com.ginicoin.message.GiniMessage;
import com.ginicoin.message.NetworkMessageManager;
import com.ginicoin.p2pnetwork.Network;
import com.ginicoin.p2pnetwork.impl.P2PNetworkListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CoinNetwork implements Network {

	public final Logger logger = LogManager.getLogger();
	final NetworkMessageManager messageManager = new NetworkMessageManager();
	final P2PNetworkListener p2pNetworkListener = new P2PNetworkListener(messageManager);

	public void run() {
		logger.info("Running the Coin Network");
		startListener();
	}

	public boolean shutdown() {
		return stopListener();
	}

	public boolean startListener() {
		logger.info("Starting the Coin network listener");
		new Thread(p2pNetworkListener).start();
		return true;
	}

	public boolean stopListener() {
		logger.info("Stopping the Coin network listener");
		return false;
	}

	@Override
	public boolean broadcastMessage(final GiniMessage message) {
		messageManager.broadcastMessage(message);
		return true;
	}
}
