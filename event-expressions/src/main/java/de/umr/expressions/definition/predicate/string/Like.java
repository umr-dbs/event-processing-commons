package de.umr.expressions.definition.predicate.string;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Compares two inputs for Like Matching.
 * @author Anna Lena Isenberg
 *
 */
public class Like extends AbstractExpression {

	/**
	 * @param left the input
	 * @param right the pattern
	 */
	public Like( Expression left, Expression right ) {
		super(left,right);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") LIKE (" + getInput(1) + ")";
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		ensureInputType(0, DataType.STRING, schema, bindings);
		ensureInputType(1, DataType.STRING, schema, bindings);
		return DataType.BOOLEAN;
	}

}
