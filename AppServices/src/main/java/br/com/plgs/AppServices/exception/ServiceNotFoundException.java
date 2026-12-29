package br.com.plgs.AppServices.exception;

public class ServiceNotFoundException extends RuntimeException {
	
    public ServiceNotFoundException(String message) {
        super(message);
    }

}
