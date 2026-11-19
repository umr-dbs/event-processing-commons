/**
 * 
 */
package de.umr.expressions.translation.compound.spatial.geometric;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.geometric.SpatialGeometryN;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SpatialGeometryNTranslator extends Translator<SpatialGeometryN, Geometry> {

	public SpatialGeometryNTranslator() {
		super(SpatialGeometryN.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_GEOMETRYN",
			2,
			(args) -> { 
				// Evaluate int constant
				try {
					int n = ExpressionTranslator.INSTANCE.translate( args.get(1), Number.class, null, null )
						.eval(null).intValue();
					return new SpatialGeometryN(args.get(0),n);
				}
				catch (TranslatorException ex) {
					throw new IncompatibleTypeException("Argument 2 of ST_GEOMETRYN needs to be a constant integral number."); 
				}
			})
		);
	}

	@Override
	protected EvaluableExpression<? extends Geometry> process(SpatialGeometryN in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings), in.getN());
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Geometry, Geometry> {
		
		/** The geometry index */
		private final int n;

		public Impl(EvaluableExpression<? extends Geometry> input, final int n)  {
			super(input );
			this.n = n;
			
		}

		@Override
		protected Geometry apply(Geometry in) {
			return in.getGeometryN(n);
		}
	}
}
