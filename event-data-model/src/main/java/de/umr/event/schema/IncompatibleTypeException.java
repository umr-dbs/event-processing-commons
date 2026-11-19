package de.umr.event.schema;

import de.umr.event.ex.EPRuntimeException;

public class IncompatibleTypeException extends EPRuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IncompatibleTypeException(String message) {
		super(message);
	}

	public IncompatibleTypeException(String message, Throwable cause) {
		super(message, cause);
	}

}
