/**
 * 
 */
package de.umr.expressions.translation.predicate.spatial;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.predicate.spatial.SpatialIsWithinDistance;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class SpatialIsWithinDistanceTranslator extends Translator<SpatialIsWithinDistance, Boolean> {

	public SpatialIsWithinDistanceTranslator() {
		super(SpatialIsWithinDistance.class, Boolean.class, new ExpressionDescription<>(
				LanguageIntegration.BY_NAME, 
				"ST_ISWITHINDISTANCE",
				3,
				(args) -> { 
					// Evaluate int constant
					try {
						double dist = ExpressionTranslator.INSTANCE.translate( args.get(0), Number.class, null, null )
							.eval(null).doubleValue();
						return new SpatialIsWithinDistance(dist, args.get(0), args.get(1)); 
					}
					catch ( IllegalArgumentException | TranslatorException ex) {
						throw new IncompatibleTypeException("Argument 1 of ST_ISWITHINDISTANCE must be a constant number expression."); 
					}
				})
			);
	}

	@Override
	protected EvaluableExpression<Boolean> process(SpatialIsWithinDistance in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		Expression l = in.getInput(0);
		Expression r = in.getInput(1);
		DataType lt = l.getDataType(schema, bindings);
		DataType rt = r.getDataType(schema, bindings);
		DataType gct = DataType.getGCT(lt, rt);

		if (gct == DataType.GEOMETRY) {
			EvaluableExpression<? extends Geometry> tl = translator.translate(l, Geometry.class, schema, bindings);
			EvaluableExpression<? extends Geometry> tr = translator.translate(r, Geometry.class, schema, bindings);
			return new Impl(tl, tr, in.getDistance());
		} else
			throw new IncompatibleTypeException("No implementation for Contains with input-types: " + lt  + " and " + rt);
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<Geometry, Geometry, Boolean> {
		
		private final double dist;
		
		public Impl(EvaluableExpression<? extends Geometry> left, EvaluableExpression<? extends Geometry> right, double dist) {
			super(left, right);
			this.dist = dist;
		}

		@Override
		protected Boolean apply(Geometry l, Geometry r) {
			return l.isWithinDistance(r,dist);
		}
	}
}
