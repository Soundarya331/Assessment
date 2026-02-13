package com.digitalhealthcare;

public class DoctorNotAvailableException extends  RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public DoctorNotAvailableException(String message) {
		super(message);
	}

}
