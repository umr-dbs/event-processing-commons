package de.umr.expressions.definition.compound.spatial.factory;

import java.util.List;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.event.schema.Attribute.DataType;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

public class SpatialLineProjection extends AbstractExpression {

    public SpatialLineProjection(Expression... input ) {
        super(input);
    }
    
    public SpatialLineProjection(List<Expression> input ) {
        super(input);
    }

    @Override
    public Attribute.DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
    	for ( int i = 0; i < getArity(); i++ ) {
    		ensureInputType(i, DataType.GEOMETRY, schema, bindings);
    	}
        return Attribute.DataType.GEOMETRY;
    }
}
