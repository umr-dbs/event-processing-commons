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
 * Calculates boundary-dimension of the input geometry.
 */
public class SpatialBoundaryDimension extends AbstractExpression {

    /**
     * @param x the input
     */
	public SpatialBoundaryDimension( Expression x) {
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
