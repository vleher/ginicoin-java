package com.ginicoin.message;

import static com.ginicoin.message.MessageProcessingStatus.DUPLICATE;
import static com.ginicoin.message.MessageProcessingStatus.ERROR;
import static com.ginicoin.message.MessageProcessingStatus.OK;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import java.net.InetSocketAddress;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class NetworkMessageManagerTest {

	private static NetworkMessageManager networkMessageManager;

	@BeforeAll
	public static void initialize() {
		networkMessageManager = new NetworkMessageManager();
	}

	@ParameterizedTest
	@MethodSource("MessageProvider")
	public void testMessageReceived(final String host, final int port, final String messageString,
			final MessageProcessingStatus expected) {
		final InetSocketAddress clientAddress = new InetSocketAddress(host, port);
		final MessageProcessingStatus result =
				networkMessageManager.messageRecieved(clientAddress, messageString);

		assertEquals(expected, result);
	}

	static Stream<Arguments> MessageProvider() {
		return Stream.of(

				// ST message tests
				arguments("localhost", 555, "8888!1!ST!tes:888!BlockId!blockHash", OK),
				arguments("localhost", 555, "885588!1!ST!ttt:66!BlockId!blockHash!ietsa!etah", OK),
				arguments("localhost", 555,
						"88iw88!1!ST!651.55.88.4:888!BlockId!blockHash!etahea!etahi!etha!etah", OK),
				arguments("localhost", 555, "8888!1!ST!tes:555!BlockId!blockHash", DUPLICATE),
				arguments("localhost", 555, "8555!1!ST!", ERROR),
				arguments("localhost", 555, "8557!1!ST!!", ERROR),
				arguments("localhost", 555, "8559!1!ST!!!!", ERROR),
				arguments("localhost", 555, "8866!-1!ST!tes:tes!Testing!Test!", ERROR),

				// GB message tests
				arguments("ll", 888, "987!6!GB!", ERROR),
				arguments("ll", 888, "1987!6!GB!ttt:!", ERROR),
				arguments("ll", 888, "9187!6!GB!sss:ttt", ERROR),
				arguments("ll", 888, "9817!6!GB!sss:888!", ERROR),
				arguments("ll", 888, "9871!6!GB!test:999!BlockId", OK),

				// Transaction message tests
				arguments("local", 666, "hTsT!9!TR!tr111!from!to!88!", OK),
				arguments("local", 666, "hTsT1!9!TR!tr111!from!to!!", ERROR),
				arguments("local", 666, "hTsT9!2!TR!tr111!!to!88!", ERROR),
				arguments("local", 666, "hTsT3!9!TR!tr111!from!!88!", ERROR),
				arguments("local", 666, "hTsT8!9!TR!tr111!!!88!", ERROR),

				// Block message tests
				arguments("lllll", 777, "sths1!8!BL!bid!t1,t2!phash!bhash", OK),
				arguments("lllll", 777, "sths12!8!BL!bid!t1,t2!phash!!bhash", ERROR),
				arguments("lllll", 777, "sths18!8!BL!bid!t1,t2!phash!", ERROR),
				arguments("lllll", 777, "sths166!8!BL!bid!!phash!bhash", ERROR),
				arguments("lllll", 777, "sths144!8!BL!bid!t1,t2!", ERROR),
				arguments("lllll", 777, "sths14s!8!BL!bid!t1,t2!!bhash", ERROR),
				arguments("lllll", 777, "sths145!8!BL!bid!t1,t2!phash!!!", ERROR),

				// Get Transaction message tests
				arguments("localhost", 8999, "55!0!GT!167.55.85.65:8888!iteeTha", OK),
				arguments("localhost", 8999, "55!0!GT!167.55.85.65:8888!iteeTha", DUPLICATE),
				arguments("local", 555, "teha!tt!GT!tttt", ERROR),
				arguments("local", 555, "teha!5!GT!", ERROR),
				arguments("local", 555, "teha!5!GT!ttttt", ERROR),
				arguments("local", 555, "sths!5!GT!ttttt:ttt", ERROR),

				// Generic messages
				arguments("151.55.88.5", 1568, "nothing", ERROR),
				arguments("151.55.88.5", 1568, "!!!!", ERROR),
				arguments("151.55.88.5", 1568, "nn!!", ERROR),
				arguments("151.55.88.5", 1568, "nothing!-!!!", ERROR),
				arguments("151.55.88.5", 1568, "nothing!555!SSS!", ERROR),
				arguments("151.55.88.5", 1568, null, ERROR));
	}

}
