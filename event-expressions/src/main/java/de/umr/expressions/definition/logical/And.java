package de.umr.expressions.definition.logical;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

import java.util.List;

/**
 * Logical AND: Evaluates to true iff both input-expression evaluate to true.
 * @author Michael Körber
 *
 */
public class And extends AbstractExpression {

	/**
	 * @param left the first input
	 * @param right the second input
	 */
	public And(Expression left, Expression right) {
		super( left, right );
	}

	public And(Expression... expressions) {
		super(expressions);
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		for (int i = 0; i < getArity(); i++) {
			ensureInputType(i, DataType.BOOLEAN, schema, bindings);
		}
		return DataType.BOOLEAN;
	}

	@Override
	public int getId() {
		if (id != null) {
			return id;
		}
		int result = 2; // make sure AND with one child has different hash than the child itself
		for (int i = 0; i < getArity(); i++) {
			result *= getInput(i).getId();
		}
		id = result;
		return result;
	}

	@Override
	public boolean isPredicate() {
		return false;
	}
}
