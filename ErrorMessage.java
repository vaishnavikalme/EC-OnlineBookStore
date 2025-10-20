package com.nt.model;

import java.util.List;
import java.util.Map;

import lombok.Data;
@Data
public class ErrorMessage {

      	private Integer statuscode;
		private String status;
		private String Message;
		private List<?>list;
		private Map<String, String> map;

		public ErrorMessage(Integer statuscode, String status, String message, List<?> list) {
			super();
			this.statuscode = statuscode;
			this.status = status;
			this.Message = message;
	        this.list = list;
		}
		public ErrorMessage(Integer statuscode, String status, String message,Map<String, String> map ) {
			super();
			this.statuscode = statuscode;
			this.status = status;
			this.Message = message;
	        this.map = map;
		}

		

	}

