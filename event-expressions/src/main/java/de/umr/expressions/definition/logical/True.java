package de.umr.expressions.definition.logical;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Logical value TRUE
 * @author Michael Körber
 *
 */
public class True extends AbstractExpression {

	public True() {
		super();
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) {
		return DataType.BOOLEAN;
	}
}
