package com.leaveflow.employee_service.exception;

public class DuplicateEmployeeException extends RuntimeException {
	public DuplicateEmployeeException(String message) {
		super(message);
	}
}
