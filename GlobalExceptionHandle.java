package com.nt.exception;


import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nt.constant.constant;
import com.nt.model.ErrorMessage;

@ControllerAdvice
public class GlobalExceptionHandle {
	@ExceptionHandler(CustomerNotFoundException.class)
public ResponseEntity<Object> handleExceptions(Exception ex){
	List<String> list=new ArrayList<>();
	list.add("Error Details:CustomerNotFound");
	list.add("ErrorMessage:"+ex.getLocalizedMessage());
	list.add("TimeStamp:"+System.currentTimeMillis());
	ErrorMessage error=new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILURE,"customer not found",list);
	return  ResponseEntity.ok(error);
	
}
	@ExceptionHandler(BookIdNotFoundException.class)
	public ResponseEntity<Object>handleExceptions1(Exception ex){
	Map<String, String> hm=new HashMap<>();
	hm.put("Error Details :","BookIdNotFound");
	hm.put("Error Message:","getLocalizedMessage"+ex.getLocalizedMessage());
	hm.put("TimeStamp :","time"+System.currentTimeMillis());
	ErrorMessage err=new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED, "Book Id not found",hm);
		
		return ResponseEntity.ok(err);
		
	}
	@ExceptionHandler(InternalServerException.class)
	public ResponseEntity<Object> handleExceptions2(Exception ex){
		List<String> list=new ArrayList<>();
		list.add("Error Details:InternalServerException");
		list.add("ErrorMessage:"+ex.getLocalizedMessage());
		list.add("TimeStamp:"+System.currentTimeMillis());
		ErrorMessage error=new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILURE,"Internal Server Error",list);
		return  ResponseEntity.ok(error);
		
	}
}
