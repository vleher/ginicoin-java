package com.ginicoin.p2pnetwork;

import java.net.InetSocketAddress;

public interface NetworkNode {
	public String getNodeName();

	public InetSocketAddress getSocketAddress();
}
