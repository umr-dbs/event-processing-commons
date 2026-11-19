package de.umr.expressions.definition.compound.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Computes a / b
 * @author Michael Körber
 *
 */
public class Divide extends AbstractExpression {

    /**
     * @param a the first input
     * @param b the second input
     */
	public Divide( Expression a, Expression b ) {
		super(a,b);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		ensureNumericInputType(0, schema, bindings);
		ensureNumericInputType(1, schema, bindings);
		return DataType.DOUBLE;
	}
	
	@Override
    public String toString() {
        return "(" + getInput(0) + " / " + getInput(1) + ")";
    }
}
