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
 * Constructs a new SpatialDimension instance
 */
public class SpatialDimension extends AbstractExpression {

    /**
     * @param x the input
     */
	public SpatialDimension( Expression x) {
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

