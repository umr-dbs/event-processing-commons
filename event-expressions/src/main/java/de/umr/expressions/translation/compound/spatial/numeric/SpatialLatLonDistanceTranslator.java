/**
 * 
 */
package de.umr.expressions.translation.compound.spatial.numeric;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.numeric.SpatialLatLonDistance;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class SpatialLatLonDistanceTranslator extends Translator<SpatialLatLonDistance, Double> {

	public SpatialLatLonDistanceTranslator() {
		super(SpatialLatLonDistance.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_LATLONDISTANCE",
			2,
			(args) -> new SpatialLatLonDistance(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected Impl process(SpatialLatLonDistance in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(
				translator.translate(in.getInput(0), Geometry.class, schema, bindings), 
				translator.translate(in.getInput(1), Geometry.class, schema, bindings));
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<Geometry, Geometry, Double> {
		
		private static final double EARTH_RADIUS = 6_378_137; // RADIUS in m
		
		public Impl(EvaluableExpression<? extends Geometry> left, EvaluableExpression<? extends Geometry> right)  {
			super( left, right );
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Double apply(Geometry l, Geometry r) {
			double lon1 = l.getCoordinate().x;
			double lat1 = l.getCoordinate().y;
			
			double lon2 = r.getCoordinate().x;
			double lat2 = r.getCoordinate().y;

			double dLat = Math.toRadians(lat2-lat1);
			double dLon = Math.toRadians(lon2-lon1);
			
			double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
					   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * 
					   Math.sin(dLon/2) * Math.sin(dLon/2);
			
			double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
			
			return EARTH_RADIUS*c;
		}
	}
}
