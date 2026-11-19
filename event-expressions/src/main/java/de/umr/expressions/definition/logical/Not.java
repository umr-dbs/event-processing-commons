package de.umr.expressions.definition.logical;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Logical NOT. Consumes a boolean expression and negates its result
 * @author Michael Körber
 *
 */
public class Not extends AbstractExpression {

	/**
	 * @param input the input expression
	 */
	public Not(Expression input) {
		super( input );
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		return ensureInputType(0, DataType.BOOLEAN, schema, bindings);
	}

	private Integer id = null;

	@Override
	public int getId() {
		if (id != null) {
			return id;
		}
		int result = -1;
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
