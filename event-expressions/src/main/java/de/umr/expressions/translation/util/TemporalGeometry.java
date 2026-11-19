package de.umr.expressions.translation.util;

import java.util.Iterator;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateFilter;
import org.locationtech.jts.geom.CoordinateSequenceComparator;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryComponentFilter;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.GeometryFilter;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;

public class TemporalGeometry extends Geometry {

	/** The serialVersionUID */
	private static final long serialVersionUID = 1L;
	private Geometry	geometry;
	private long[]		timestamps;

	public TemporalGeometry(Geometry geometry, long[] timestamps, GeometryFactory factory) {
		super(factory);
		this.geometry = geometry;
		this.timestamps = timestamps;
	}

	@Override
	public String getGeometryType() {
		return geometry.getGeometryType();
	}

	@Override
	public Coordinate getCoordinate() {
		return geometry.getCoordinate();
	}

	@Override
	public Coordinate[] getCoordinates() {
		return geometry.getCoordinates();
	}

	@Override
	public int getNumPoints() {
		return geometry.getNumPoints();
	}

	@Override
	public boolean isEmpty() {
		return geometry.isEmpty();
	}

	@Override
	public int getDimension() {
		return geometry.getDimension();
	}

	@Override
	public Geometry getBoundary() {
		return geometry.getBoundary();
	}

	@Override
	public int getBoundaryDimension() {
		return geometry.getBoundaryDimension();
	}

	@Override
	public Geometry reverse() {
		throw new UnsupportedOperationException();
	}

	@Override
	public boolean equalsExact(Geometry geometry, double v) {
		return geometry.equalsExact(geometry, v);
	}

	@Override
	public void apply(CoordinateFilter coordinateFilter) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void apply(CoordinateSequenceFilter coordinateSequenceFilter) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void apply(GeometryFilter geometryFilter) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void apply(GeometryComponentFilter geometryComponentFilter) {
		throw new UnsupportedOperationException();
	}

	@Override
	public void normalize() {
		geometry.normalize();
	}

	@Override
	protected Envelope computeEnvelopeInternal() {
		throw new UnsupportedOperationException();
	}

	@Override
	protected int compareToSameClass(Object o) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected int compareToSameClass(Object o, CoordinateSequenceComparator coordinateSequenceComparator) {
		throw new UnsupportedOperationException();
	}

	@Override
	public String toText() {
		return geometry.toText();
	}

	public long[] getTimestamps() {
		return timestamps;
	}
	
	public Geometry getContainedGeometry() {
		return geometry;
	}

	public Iterator<TemporalCoordinate> iterator() {
		return new Iterator<TemporalCoordinate>() {

			private int pointer = 0;

			@Override
			public boolean hasNext() {
				return pointer < getNumPoints();
			}

			@Override
			public TemporalCoordinate next() {
				return new TemporalCoordinate(getCoordinates()[pointer], timestamps[pointer++]);
			}
		};
	}

	@Override
	public String toString() {
		return geometry.toString();
	}

	public class TemporalCoordinate {

		private Coordinate	coordinate;
		private long		timestamp;

		public TemporalCoordinate(Coordinate coordinate, long timestamp) {
			this.coordinate = coordinate;
			this.timestamp = timestamp;
		}

		public Coordinate getCoordinate() {
			return coordinate;
		}

		public long getTimestamp() {
			return timestamp;
		}
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	protected TemporalGeometry copyInternal() {
		long[] timestamps = new long[this.timestamps.length];
		System.arraycopy(this.timestamps, 0, timestamps, 0, timestamps.length);
		return new TemporalGeometry(geometry.copy(), timestamps, geometry.getFactory());
	}

	@Override
	protected TemporalGeometry reverseInternal() {
		long[] timestamps = new long[this.timestamps.length];
		System.arraycopy(this.timestamps, 0, timestamps, 0, timestamps.length);
		return new TemporalGeometry(geometry.reverse(), timestamps, geometry.getFactory());
	}

	protected static final int TYPECODE_POINT = 0;
	protected static final int TYPECODE_MULTIPOINT = 1;
	protected static final int TYPECODE_LINESTRING = 2;
	protected static final int TYPECODE_LINEARRING = 3;
	protected static final int TYPECODE_MULTILINESTRING = 4;
	protected static final int TYPECODE_POLYGON = 5;
	protected static final int TYPECODE_MULTIPOLYGON = 6;
	protected static final int TYPECODE_GEOMETRYCOLLECTION = 7;

	@Override
	protected int getTypeCode() {
		if ( geometry instanceof Point )
			return TYPECODE_POINT;
		else if ( geometry instanceof MultiPoint )
			return TYPECODE_MULTIPOINT;
		else if ( geometry instanceof LinearRing )
			return TYPECODE_LINEARRING;
		else if ( geometry instanceof LineString )
			return TYPECODE_LINESTRING;
		else if ( geometry instanceof MultiLineString )
			return TYPECODE_MULTILINESTRING;
		else if ( geometry instanceof Polygon )
			return TYPECODE_POLYGON;
		else if ( geometry instanceof MultiPolygon )
			return TYPECODE_MULTIPOLYGON;
		else if ( geometry instanceof GeometryCollection )
			return TYPECODE_GEOMETRYCOLLECTION;
		else
			return Integer.MAX_VALUE;
	}
}
