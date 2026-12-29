package br.com.plgs.AppServices.exception;

public class CustomerNotFoundException extends RuntimeException {
	
    public CustomerNotFoundException(String message) {
        super(message);
    }

}