package de.umr.expressions.definition.atomic;

import de.umr.event.schema.Attribute.DataType;

/**
 * A constant double value
 * @author Michael Körber
 */
public class DoubleConstant extends Constant<Double> {

	/**
	 * @param value The value
	 */
	public DoubleConstant(Double value) {
		super(value,DataType.DOUBLE);
	}
}
