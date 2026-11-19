package de.umr.expressions.definition.compound.spatial.temporal;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

public class SpatialMakeTemporalLine extends AbstractExpression {

    public SpatialMakeTemporalLine(Expression a) {
        super(a);
    }

    @Override
    public Attribute.DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
    	return ensureInputType(0, DataType.GEOMETRY, schema, bindings);
    }
}
