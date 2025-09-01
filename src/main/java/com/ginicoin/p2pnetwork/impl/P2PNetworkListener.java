package com.ginicoin.p2pnetwork.impl;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import com.ginicoin.GiniApplication;
import com.ginicoin.message.NetworkMessageManager;
import com.ginicoin.p2pnetwork.NetworkListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class P2PNetworkListener implements NetworkListener {

	private Logger logger = LogManager.getLogger();
	private NetworkMessageManager messageManager;

	public P2PNetworkListener(NetworkMessageManager messageManager) {
		this.messageManager = messageManager;
	}

	@Override
	public void run() {
		logger.info("Running network listener");

		try (DatagramChannel socketListener = DatagramChannel.open()) {
			// TODO: make the max message configurable
			ByteBuffer receivedData = ByteBuffer.allocate(256);

			// TODO: make the address and port configurable
			InetSocketAddress socketAddress =
					new InetSocketAddress("localhost", GiniApplication.port);
			socketListener.bind(socketAddress);

			while (true) {
				SocketAddress clientAddress = socketListener.receive(receivedData);
				receivedData.flip();

				byte[] byteArray = new byte[receivedData.limit()];
				receivedData.get(byteArray, 0, receivedData.limit());

				String dataAsString = new String(byteArray);
				logger.info("Received data: {} from {}", dataAsString, clientAddress);
				receivedData.clear();

				messageManager.messageRecieved(clientAddress, dataAsString);
			}

		} catch (IOException se) {
			logger.error("Error listening on socket: ", se);
		}
	}

}
