/**
 * 
 */
package de.umr.expressions.translation.compound.spatial.geometric;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Point;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.geometric.SpatialInteriorPoint;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SpatialInteriorPointTranslator extends Translator<SpatialInteriorPoint, Point> {

	public SpatialInteriorPointTranslator() {
		super(SpatialInteriorPoint.class, Point.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_INTERIORPOINT",
			1,
			(args) -> new SpatialInteriorPoint(args.get(0))) 
		);
	}

	@Override
	protected Impl process(SpatialInteriorPoint in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings));
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Geometry, Point> {

		public Impl(EvaluableExpression<? extends Geometry> input)  {
			super(input );
		}

		@Override
		protected Point apply(Geometry in) {
			return in.getCentroid();
		}
	}
}
