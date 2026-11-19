package de.umr.expressions.definition.atomic;

import de.umr.event.schema.Attribute.DataType;

/**
 * A constant long value
 * @author Michael Körber
 */
public class LongConstant extends Constant<Long> {

    /**
     * @param value The value
     */
	public LongConstant(Long value) {
		super(value,DataType.LONG);
	}

}
