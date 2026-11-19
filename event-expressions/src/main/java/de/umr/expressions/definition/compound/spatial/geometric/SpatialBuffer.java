/**
 * 
 */
package de.umr.expressions.definition.compound.spatial.geometric;

import org.locationtech.jts.operation.buffer.BufferParameters;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.AbstractExpression;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

public class SpatialBuffer extends AbstractExpression {

	/** The CapStyle */
	private final CapStyle capStyle;

	/** The buffer's distance */
	private final double distance;
	
    /**
     * @param x the input
     * @param distance the distance value
     * @param capStyle the capStyle value 
     */
	public SpatialBuffer( Expression x, double distance, CapStyle capStyle) {
		super(x);
		this.distance = distance;
		this.capStyle = capStyle;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException {
		return ensureInputType(0, DataType.GEOMETRY, schema, bindings);
	}

	public double getDistance(){
		return distance;
	}
	

	public CapStyle getCapStyle(){
		return capStyle;
	}
	
	/**
	* Describes the ending style of a buffer applied to a geometry.
	* 
	* @author Michael Körber
	*/
	public static enum CapStyle {
		ROUND(BufferParameters.CAP_ROUND), FLAT(BufferParameters.CAP_FLAT), SQUARE(BufferParameters.CAP_SQUARE);

	    /** The jts internal value for this cap-style */
	    public final int jtsValue;

	    /**
	     * Constructs a new CapStyle instance
	     * 
	     * @param jtsValue The jts internal value for this cap-style
	     */
	    private CapStyle(int jtsValue) {
	    	this.jtsValue = jtsValue;
	    }
	}
	
}

