/**
 * 
 */
package de.umr.expressions.definition.compound.string;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * @author Anna Lena Isenberg
 *
 */
public class StringConcatenate extends AbstractExpression {

    /**
     * @param left the left input expression
     * @param right the right input expression
     */
	public StringConcatenate(Expression left, Expression right) {
		super(left, right);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "" + getInput(0) + " " + getInput(1);
	}

	
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings)
			throws IncompatibleTypeException, SchemaException {
		ensureInputType(0, DataType.STRING, schema, bindings);
		ensureInputType(1, DataType.STRING, schema, bindings);
		return DataType.STRING;
	}

}

