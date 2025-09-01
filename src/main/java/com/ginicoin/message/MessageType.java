package com.ginicoin.message;

public enum MessageType {
	ST("STATUS"), TR("TRANSACTION"), BL("BLOCK"), GB("GETBLOCK"), GT("GETTRANSACTION");

	private String messageType;

	MessageType(String mType) {
		this.messageType = mType;
	}

	public String getMessageType() {
		return messageType;
	}

}
