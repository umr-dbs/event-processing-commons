package de.umr.expressions.definition.predicate.spatial;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the left input is disjoint with the right one
 */
public class SpatialDisjoint extends AbstractExpression{
	

    /**
     * @param left the first input
     * @param right the second input
     */
	public SpatialDisjoint(Expression left, Expression right ) {
		super(left,right);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") is disjoint with (" + getInput(1) + ")";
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
