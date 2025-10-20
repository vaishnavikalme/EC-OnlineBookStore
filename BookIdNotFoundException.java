package com.nt.exception;

public class BookIdNotFoundException extends RuntimeException{
	public static final Long serialVersionId=1L;
public BookIdNotFoundException(String msg) {
	super(msg);
}
}
