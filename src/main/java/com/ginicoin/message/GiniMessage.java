package com.ginicoin.message;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.p2pnetwork.impl.P2PNetworkNode;

/**
 * An interface for all the messages processed on the network.
 */
public interface GiniMessage {

	public String getMessageId();

	public String getMessageInNetworkFormat();

	// TODO: this should be a peer node and not a socket
	public SocketAddress getClientAddress();

	public Optional<P2PNetworkNode> getSenderNode();

	public MessageType getMessageType();

	public Integer getHopCount();
}
