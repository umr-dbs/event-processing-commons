/**
 * 
 */
package de.umr.expressions.definition.compound.spatial.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Calculates the number geometries of the input geometry collection. Returns 1
 * if the input is not a collection.
 */
public class SpatialNumGeometries extends AbstractExpression {

    /**
     * @param x the input
     */
	public SpatialNumGeometries( Expression x) {
		super(x);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		ensureInputType(0, DataType.GEOMETRY, schema, bindings);
		return DataType.INTEGER;
	}
}
