package de.umr.expressions.translation.util;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;

public class TemporalGeometryFactory extends GeometryFactory {

    /** The serialVersionUID */
	private static final long serialVersionUID = 1L;

	public TemporalGeometry createTemporalLineString(Coordinate[] coordinates, long[] timestamps) {
        if(coordinates.length != timestamps.length)
            throw new UnsupportedOperationException("Number of coordinates and timestamps does not match");
        LineString lineString = createLineString(coordinates != null ? this.getCoordinateSequenceFactory().create(coordinates) : null);
        return new TemporalGeometry(lineString, timestamps, this);
    }

}
