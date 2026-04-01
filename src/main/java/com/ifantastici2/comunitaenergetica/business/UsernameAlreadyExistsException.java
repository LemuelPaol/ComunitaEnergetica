package com.ifantastici2.comunitaenergetica.business;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class UsernameAlreadyExistsException extends BusinessException {
	public UsernameAlreadyExistsException() {}


	public UsernameAlreadyExistsException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}


	public UsernameAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
	}


	public UsernameAlreadyExistsException(String message) {
		super(message);
	}

	
	public UsernameAlreadyExistsException(Throwable cause) {
		super(cause);
	}
}
