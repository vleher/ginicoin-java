package com.ginicoin.message.parser;

import java.net.SocketAddress;
import java.util.Optional;
import com.ginicoin.message.GiniMessage;


public interface ParserManager {

	public Optional<GiniMessage> parseMessage(String message, SocketAddress clientAddress);

}
