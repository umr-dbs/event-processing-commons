/**
 * 
 */
package de.umr.expressions.definition.compound.spatial.geometric;

import java.util.List;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

public class SpatialGeometryCollection extends AbstractExpression {

    /**
     * @param x the inputs
     */
	public SpatialGeometryCollection( Expression... x) {
		super(x);
	}
	
	/**
     * @param x the inputs
     */
	public SpatialGeometryCollection( List<Expression> x) {
		super(x);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		for ( int i = 0; i < getArity(); i++ ) {
    		ensureInputType(i, DataType.GEOMETRY, schema, bindings);
    	}
        return Attribute.DataType.GEOMETRY;
	}
}

