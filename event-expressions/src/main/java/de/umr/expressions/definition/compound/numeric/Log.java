package de.umr.expressions.definition.compound.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Computes log(x) with base b.
 * @author Michael Körber
 *
 */
public class Log extends AbstractExpression {

    /**
     * @param x the first input
     * @param b the second input
     */
	public Log( Expression x, Expression b ) {
		super(x,b);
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
}
