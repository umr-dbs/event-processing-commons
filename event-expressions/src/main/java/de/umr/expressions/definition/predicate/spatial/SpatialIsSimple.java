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
 * Checks if the input is a simple geometry
 */
public class SpatialIsSimple extends AbstractExpression{
	

    /**
     * @param left the first input
     * @param right the second input
     */
	public SpatialIsSimple(Expression input) {
		super(input);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") is simple";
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



