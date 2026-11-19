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
 * Retrieves the n-th geometry out of a geometry collection. The input geometry
 * is returned if it is not a collection.
 */
public class SpatialGeometryN extends AbstractExpression {

	private final int n;
	
    /**
     * @param x the input
     */
	public SpatialGeometryN( Expression x, int n) {
		super(x);
		this.n = n;
	}
	
	public int getN(){
		return n;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		return ensureInputType(0, DataType.GEOMETRY, schema, bindings);
	}
}


