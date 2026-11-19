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
 * Calculates a normalized version of the input geometry.
 */
public class SpatialNorm extends AbstractExpression {

    /**
     * @param x the input
     */
	public SpatialNorm( Expression x) {
		super(x);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		return ensureInputType(0, DataType.GEOMETRY, schema, bindings);
	}
}

