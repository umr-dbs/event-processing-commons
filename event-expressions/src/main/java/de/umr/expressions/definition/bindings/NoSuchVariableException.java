package de.umr.expressions.definition.bindings;

import de.umr.event.schema.SchemaException;

/**
 * Indicates that a specific variable could not be found.
 * @author Michael Körber
 *
 */
public class NoSuchVariableException extends SchemaException {

    private static final long serialVersionUID = 1L;

    public NoSuchVariableException(String message, Throwable cause) {
        super(message, cause);
    }

    public NoSuchVariableException(String message) {
        super(message);
    }
}
