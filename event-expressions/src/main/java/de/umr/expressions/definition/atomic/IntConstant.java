package de.umr.expressions.definition.atomic;

import de.umr.event.schema.Attribute.DataType;

/**
 * A constant int value
 * @author Michael Körber
 */
public class IntConstant extends Constant<Integer> {

    /**
     * @param value The value
     */
	public IntConstant(Integer value) {
		super(value,DataType.INTEGER);
	}

}
