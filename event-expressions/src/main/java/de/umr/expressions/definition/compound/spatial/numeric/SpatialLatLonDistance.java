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
 * Calculates the distance in meters between the two input geometries whose coordinates
 * are in lat/lon format.
 */
public class SpatialLatLonDistance extends AbstractExpression {

    /**
     * @param x the first input
     * @param y the second input
     */
	public SpatialLatLonDistance( Expression x, Expression y) {
		super(x, y);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		ensureInputType(0, DataType.GEOMETRY, schema, bindings);
		ensureInputType(1, DataType.GEOMETRY, schema, bindings);
		return DataType.DOUBLE;
	}
}

