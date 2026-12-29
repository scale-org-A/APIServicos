package br.com.plgs.AppServices.exception;

public class TokenExpiredException extends RuntimeException {
	
    public TokenExpiredException(String message) {
        super(message);
    }

}