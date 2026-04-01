package com.ifantastici2.comunitaenergetica.business;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class MembroNotFoundException extends BusinessException {
	public MembroNotFoundException() {}


	public MembroNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}


	public MembroNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}


	public MembroNotFoundException(String message) {
		super(message);
	}

	
	public MembroNotFoundException(Throwable cause) {
		super(cause);
	}
}
