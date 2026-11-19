package de.umr.event.schema;

import de.umr.event.ex.EPRuntimeException;

public class SchemaException extends EPRuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SchemaException(String message) {
		super(message);
	}

	public SchemaException(String message, Throwable cause) {
		super(message, cause);
	}

}
