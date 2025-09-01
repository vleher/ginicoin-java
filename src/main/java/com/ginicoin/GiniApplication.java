package com.ginicoin;

import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.List;

import com.coinetwork.CoinNetwork;
import com.ginetwork.GINetwork;
import com.ginicoin.blockchain.Block;
import com.ginicoin.blockchain.BlockImpl;
import com.ginicoin.message.MessageType;
import com.ginicoin.message.impl.StatusMessage;
import com.ginicoin.p2pnetwork.Network;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;
import org.apache.commons.configuration2.XMLConfiguration;
import org.apache.commons.configuration2.builder.fluent.Configurations;
import org.apache.commons.configuration2.ex.ConfigurationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * TODO: Rename the Application
 */
public class GiniApplication implements Runnable {
	private static final Logger logger = LogManager.getLogger();

	public static int port = 8799;

	public static void main(String[] args) {
		logger.info("Started the Gini Application");
		port = Integer.parseInt(args[0]);
		GiniApplication giniApplication = new GiniApplication();
		giniApplication.run();
	}

	public void run() {
		logger.info("Running the Gini Application");
		// Load application configuration file
		XMLConfiguration configuration = null;
		try {
			configuration = new Configurations().xml("app-config.xml");
		} catch (ConfigurationException e) {
			logger.error(e);
			return;
		}

		// start the global identity network
		Network giNetwork = new GINetwork();
		giNetwork.run();

		// Authenticate the User against the global identity network

		// Load network configuration file

		// Load the known peers

		// Load the known blocks

		// Start the coin network
		Network coinNetwork = new CoinNetwork();
		coinNetwork.run();

		// Broadcast a status message
		InetSocketAddress myAddress = new InetSocketAddress("localhost", port);
		P2PNetworkNode myNode = new P2PNetworkNode("self", myAddress.getHostName(), myAddress);
		List<Block> blockList = Arrays.asList(new BlockImpl());

		giNetwork.broadcastMessage(new StatusMessage("S1", myAddress, MessageType.ST, 100, myNode, blockList));
	}

}
