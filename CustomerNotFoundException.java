package com.nt.exception;

public class CustomerNotFoundException extends RuntimeException {
	public static final Long serialVersionId=1L;
public CustomerNotFoundException(String msg) {
	super(msg);
}
}
