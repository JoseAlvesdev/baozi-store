package br.com.baozistore.exception;

public class CustomerHasOrdersException extends RuntimeException {
	
	public CustomerHasOrdersException(String message) {
		super(message);
	}

}
