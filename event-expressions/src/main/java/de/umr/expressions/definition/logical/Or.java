package de.umr.expressions.definition.logical;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Logical AND: Evaluates to true if at least one of the input-expressions evaluates to true
 * @author Michael Körber
 *
 */
public class Or extends AbstractExpression {

    /**
     * @param left the first input
     * @param right the second input
     */
	public Or(Expression left, Expression right) {
		super( left, right );
	}

	public Or(Expression... expressions) {
		super(expressions);
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		ensureInputType(0, DataType.BOOLEAN, schema, bindings);
		ensureInputType(1, DataType.BOOLEAN, schema, bindings);
		return DataType.BOOLEAN;
	}

	@Override
	public int getId() {
		if (id != null) {
			return id;
		}
		int result = 1; // make sure OR with one child has different hash
		for (int i = 0; i < getArity(); i++) {
			result += getInput(i).getId();
		}
		id = result;
		return result;
	}

	@Override
	public boolean isPredicate() {
		return false;
	}
}
