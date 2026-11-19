/**
 * 
 */
package de.umr.expressions.definition.predicate.spatial;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the input is a rectangle 
 */
public class SpatialIsRectangle extends AbstractExpression{
	

    /**
     * @param left the first input
     * @param right the second input
     */
	public SpatialIsRectangle(Expression input) {
		super(input);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") is rectangle";
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		ensureInputType(0, DataType.GEOMETRY, schema, bindings);
		return DataType.BOOLEAN;
	}
}


