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
import de.umr.expressions.definition.compound.spatial.geometric.SpatialSymDifference;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class SpatialSymDifferenceTranslator extends Translator<SpatialSymDifference, Geometry> {

	public SpatialSymDifferenceTranslator() {
		super(SpatialSymDifference.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_SYMDIFFERENCE",
			2,
			(args) -> new SpatialSymDifference(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected Impl process(SpatialSymDifference in, ExpressionTranslator translator, EventSchema schema,
			Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings),
				translator.translate(in.getInput(1), Geometry.class, schema, bindings));
	}

	private static final class Impl extends EVAbstractBinaryExpression<Geometry, Geometry, Geometry> {

		public Impl(EvaluableExpression<? extends Geometry> left, EvaluableExpression<? extends Geometry> right) {
			super(left, right);
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Geometry apply(Geometry l, Geometry r) {
			return l.symDifference(r);
		}
	}

}
