package com.nt.exception;

public class InternalServerException  extends RuntimeException{
	public static final Long serialVersionId=1L;
	public InternalServerException(String msg) {
		super(msg);
	}
}
