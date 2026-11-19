package de.umr.expressions.definition.compound.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;


/**
 * Computes a^b
 * @author Michael Körber
 *
 */
public class Pow  extends AbstractExpression {

    /**
     * @param a the first input
     * @param b the second input
     */
	public Pow( Expression a, Expression b ) {
		super(a,b);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema,Bindings bindings) throws IncompatibleTypeException {
		DataType l = ensureNumericInputType(0, schema, bindings);
		DataType r = ensureNumericInputType(1, schema, bindings);
		DataType gct = DataType.getGCT(l, r);
		switch ( gct ) {
			case BYTE:
			case SHORT:
			case INTEGER:
			case LONG:
				return DataType.LONG;
			case FLOAT:
			case DOUBLE:
				return DataType.DOUBLE;
			default:
				throw new IncompatibleTypeException("Add can only be applied to numeric types.");
		}
	}
	
	@Override
    public String toString() {
        return "(" + getInput(0) + "^" + getInput(1) + ")";
    }
}
