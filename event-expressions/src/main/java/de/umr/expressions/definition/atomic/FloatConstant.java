package de.umr.expressions.definition.atomic;

import de.umr.event.schema.Attribute.DataType;

/**
 * A constant float value
 * @author Michael Körber
 */
public class FloatConstant extends Constant<Float> {

    /**
     * @param value The value
     */
	public FloatConstant(Float value) {
		super(value,DataType.FLOAT);
	}
}
