package com.ifantastici2.comunitaenergetica.business;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class CERAlreadyExistsException extends BusinessException {
	public CERAlreadyExistsException() {
	}


	public CERAlreadyExistsException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}


	public CERAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
	}


	public CERAlreadyExistsException(String message) {
		super(message);
	}


	public CERAlreadyExistsException(Throwable cause) {
		super(cause);
	}
}