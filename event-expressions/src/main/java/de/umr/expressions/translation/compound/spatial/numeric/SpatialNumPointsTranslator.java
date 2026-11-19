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
import de.umr.expressions.definition.compound.spatial.numeric.SpatialNumPoints;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SpatialNumPointsTranslator extends Translator<SpatialNumPoints, Integer> {

	public SpatialNumPointsTranslator() {
		super(SpatialNumPoints.class, Integer.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_NUMPOINTS",
			1,
			(args) -> new SpatialNumPoints(args.get(0))) 
		);
	}

	@Override
	protected Impl process(SpatialNumPoints in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings));
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Geometry, Integer> {
		
		public Impl(EvaluableExpression<? extends Geometry> input)  {
			super( input );
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Integer apply(Geometry in) {
			return in.getNumPoints();
		}
	}
}
