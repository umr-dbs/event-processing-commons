package de.umr.expressions.definition.compound.numeric;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Computes the cosine of x
 * @author Michael Körber
 *
 */
public class ACos extends AbstractExpression {

    /**
     * @param x the input
     */
	public ACos( Expression x ) {
		super(x);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		ensureNumericInputType(0, schema, bindings);
		return DataType.DOUBLE;
	}
}
