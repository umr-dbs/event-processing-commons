package de.umr.expressions.definition.compound.spatial.factory;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

public class SpatialMakePoint extends AbstractExpression {

    public SpatialMakePoint( Expression a, Expression b ) {
        super(a,b);
    }

    @Override
    public Attribute.DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
    	ensureNumericInputType(0, schema, bindings);
    	ensureNumericInputType(1, schema, bindings);
        return Attribute.DataType.GEOMETRY;
    }
}
