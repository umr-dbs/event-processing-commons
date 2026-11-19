package de.umr.event.schema;

/**
 * A SchemaProvider allows to query the schema of streams by their names.
 */
public interface SchemaProvider {

	/**
	 * Retrieves the schema of the stream with the given name.
	 * 
	 * @param name
	 *            The name of the stream.
	 * @return The schema.
	 * @throws IllegalArgumentException
	 *             If no stream with the given name exists.
	 */
	EventSchema getSchema(String name) throws IllegalArgumentException;
}
