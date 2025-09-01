package com.ginicoin.p2pnetwork.impl;

import java.net.InetSocketAddress;

import com.ginicoin.p2pnetwork.NetworkNode;

/**
 * This is the P2P Network Node implementation.
 */
public class P2PNetworkNode implements NetworkNode {
	private final String nodeName;
	private final String nodeId;
	private final InetSocketAddress udpAddress;
	private InetSocketAddress tcpAddress;
	private Integer penaltyPoints;

	public P2PNetworkNode(final String nodeName, final String nodeId,
			final InetSocketAddress socketAddress) {
		this.nodeName = nodeName;
		this.nodeId = nodeId;
		this.udpAddress = socketAddress;
	}

	@Override
	public InetSocketAddress getSocketAddress() {
		return udpAddress;
	}

	public String getHostname() {
		return udpAddress.getHostName();
	}

	public int getPort() {
		return udpAddress.getPort();
	}

	@Override
	public String getNodeName() {
		return nodeName;
	}

	public String getNodeId() {
		return nodeId;
	}

	public InetSocketAddress getUdpAddress() {
		return udpAddress;
	}

	public InetSocketAddress getTcpAddress() {
		return tcpAddress;
	}

	public Integer getPenaltyPoints() {
		return penaltyPoints;
	}

	@Override
	public String toString() {
		return getHostname() + ":" + getPort();
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nodeId == null) ? 0 : nodeId.hashCode());
		result = prime * result + ((nodeName == null) ? 0 : nodeName.hashCode());
		result = prime * result + ((udpAddress == null) ? 0 : udpAddress.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		P2PNetworkNode other = (P2PNetworkNode) obj;
		if (nodeId == null) {
			if (other.nodeId != null)
				return false;
		} else if (!nodeId.equals(other.nodeId))
			return false;
		if (nodeName == null) {
			if (other.nodeName != null)
				return false;
		} else if (!nodeName.equals(other.nodeName))
			return false;
		if (udpAddress == null) {
			if (other.udpAddress != null)
				return false;
		} else if (!udpAddress.equals(other.udpAddress))
			return false;
		return true;
	}

}
