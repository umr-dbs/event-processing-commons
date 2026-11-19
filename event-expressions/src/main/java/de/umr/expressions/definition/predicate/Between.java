package de.umr.expressions.definition.predicate;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the left input is less than the right one
 * @author Michael Körber
 *
 */
public class Between extends AbstractExpression {

    /**
     * @param value the input expression
     * @param lower the lower bound
	 * @param upper the upper bound
     */
	public Between( Expression value, Expression lower, Expression upper ) {
		super(value,lower,upper);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") BETWEEN (" + getInput(1) + ") AND (" + getInput(2) + ")";
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		ensureNumericInputType(0, schema, bindings);
		ensureNumericInputType(1, schema, bindings);
		ensureNumericInputType(2, schema, bindings);
		return DataType.BOOLEAN;
	}

}
