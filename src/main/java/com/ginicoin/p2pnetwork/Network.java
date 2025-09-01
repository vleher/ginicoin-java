package com.ginicoin.p2pnetwork;

import com.ginicoin.message.GiniMessage;

public interface Network extends Runnable {

	// Network functions
	public boolean shutdown();

	// Server related functions
	public boolean startListener();

	public boolean stopListener();

	// Client related functions
	public boolean broadcastMessage(GiniMessage message);
}
