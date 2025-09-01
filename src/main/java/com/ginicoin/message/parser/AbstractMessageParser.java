package com.ginicoin.message.parser;

import java.net.InetSocketAddress;
import java.util.Optional;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;

public abstract class AbstractMessageParser implements MessageParser {
	protected Optional<P2PNetworkNode> parseNetworkNode(String socketAddress) {
		InetSocketAddress senderAddress = null;
		if (socketAddress == null || socketAddress.isEmpty())
			return Optional.empty();

		String[] address = socketAddress.split(":");
		if (address.length < 2)
			return Optional.empty();

		try {
			int port = Integer.parseInt(address[1]);
			senderAddress = new InetSocketAddress(address[0], port);
		} catch (Exception e) {
			return Optional.empty();
		}

		P2PNetworkNode networkNode = new P2PNetworkNode(senderAddress.getHostString(),
				senderAddress.getHostString(), senderAddress);
		return Optional.ofNullable(networkNode);
	}

}
