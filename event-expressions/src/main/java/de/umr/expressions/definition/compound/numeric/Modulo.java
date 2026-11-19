package de.umr.expressions.definition.compound.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Computes a - b
 * @author Michael Körber
 *
 */
public class Modulo extends AbstractExpression {

    /**
     * @param a the first input
     * @param b the second input
     */
	public Modulo( Expression a, Expression b ) {
		super(a,b);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
		DataType l = ensureNumericInputType(0, schema, bindings);
		DataType r = ensureNumericInputType(0, schema, bindings);
		return DataType.getGCT(l, r);
	}

    @Override
    public String toString() {
        return "(" + getInput(0) + " - " + getInput(1) + ")";
    }
	
	
}
