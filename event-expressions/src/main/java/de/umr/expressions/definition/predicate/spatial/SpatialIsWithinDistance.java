package de.umr.expressions.definition.predicate.spatial;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the left input is within distance from the right one
 */
public class SpatialIsWithinDistance extends AbstractExpression{
	
	private final double distance;

    /**
     * @param distance the distance
     * @param left the first input
     * @param right the second input
     */
	public SpatialIsWithinDistance(double distance, Expression left, Expression right ) {
		super(left,right);
	    this.distance = distance;
	  }

	public double getDistance() {
		return distance;
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") is within " + distance + " distance from (" + getInput(1) + ")";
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
