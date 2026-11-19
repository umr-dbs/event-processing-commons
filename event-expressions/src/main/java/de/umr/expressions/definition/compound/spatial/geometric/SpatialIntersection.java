/**
 * 
 */
package de.umr.expressions.definition.compound.spatial.geometric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Calculates the intersection of the given input geometries.
 */
public class SpatialIntersection extends AbstractExpression {

    /**
     * @param x the first input
     * @param y the seond input
     */
	public SpatialIntersection( Expression x, Expression y) {
		super(x, y);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		ensureInputType(0, DataType.GEOMETRY, schema, bindings);
		ensureInputType(1, DataType.GEOMETRY, schema, bindings);
		return DataType.GEOMETRY;
	}
}

