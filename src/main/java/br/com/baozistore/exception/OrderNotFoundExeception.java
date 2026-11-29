package br.com.baozistore.exception;

public class OrderNotFoundExeception extends RuntimeException {
	
	public OrderNotFoundExeception(String message) {
		super(message);
	}
	
}
