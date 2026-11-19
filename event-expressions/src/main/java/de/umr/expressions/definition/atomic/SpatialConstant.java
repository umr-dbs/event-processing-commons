/**
 * 
 */
package de.umr.expressions.definition.atomic;

import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.Attribute.DataType;

public class SpatialConstant extends Constant<Geometry> {

    /**
     * @param value The value
     */
	public SpatialConstant(Geometry value) {
		super(value,DataType.GEOMETRY);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return value == null ? "null" : "'" + value + "'";
	}
}
