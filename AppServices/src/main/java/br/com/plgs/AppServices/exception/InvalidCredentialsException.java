package br.com.plgs.AppServices.exception;

public class InvalidCredentialsException extends RuntimeException {
	
    public InvalidCredentialsException(String message) {
        super(message);
    }

}
