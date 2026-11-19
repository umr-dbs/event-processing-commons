package de.umr.expressions.definition.predicate;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Checks if the left input is greater than or equal to the right one
 * @author Michael Körber
 *
 */
public class GreaterEq extends AbstractExpression {

    /**
     * @param left the first input
     * @param right the second input
     */
	public GreaterEq( Expression left, Expression right ) {
		super(left,right);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return "(" + getInput(0) + ") >= (" + getInput(1) + ")";
	}
	
	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		DataType dt1 = getInput(0).getDataType(schema, bindings);
		DataType dt2 = getInput(2).getDataType(schema, bindings);
		
		if ( (dt1.isNumeric() && dt2.isNumeric()) || (dt1 == dt2 && dt1 != DataType.GEOMETRY) )
			return DataType.BOOLEAN;
		else
			throw new IncompatibleTypeException("Incompatible types for greater than or equal to comparison.");
	}
}
