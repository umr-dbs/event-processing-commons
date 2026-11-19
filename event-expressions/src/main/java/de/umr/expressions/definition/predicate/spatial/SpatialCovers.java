package de.umr.expressions.definition.predicate.spatial;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the left input covers the right one
 */
public class SpatialCovers extends AbstractExpression{
	

    /**
     * @param left the first input
     * @param right the second input
     */
	public SpatialCovers(Expression left, Expression right ) {
		super(left,right);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") covers (" + getInput(1) + ")";
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		ensureInputType(0, DataType.GEOMETRY, schema, bindings);
		ensureInputType(1, DataType.GEOMETRY, schema, bindings);
		return DataType.BOOLEAN;
	}
}
