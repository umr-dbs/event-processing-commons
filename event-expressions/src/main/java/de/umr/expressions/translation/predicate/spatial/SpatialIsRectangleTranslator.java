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
import de.umr.expressions.definition.predicate.spatial.SpatialIsRectangle;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SpatialIsRectangleTranslator extends Translator<SpatialIsRectangle, Boolean> {

	public SpatialIsRectangleTranslator() {
		super(SpatialIsRectangle.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_ISRECTANGLE", 
			1, 
			(args) -> new SpatialIsRectangle(args.get(0))) 
		);
	}

	@Override
	protected EvaluableExpression<Boolean> process(SpatialIsRectangle in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		Expression l = in.getInput(0);
		DataType lt = l.getDataType(schema, bindings);

		if (lt == DataType.GEOMETRY) {
			EvaluableExpression<? extends Geometry> tl = translator.translate(l, Geometry.class, schema, bindings);
			return new Impl(tl);
		} else
			throw new IncompatibleTypeException("No implementation for isRectangle with input-type: " + lt);
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Geometry, Boolean>  {
		public Impl(EvaluableExpression<? extends Geometry> input) {
			super(input);
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Boolean apply(Geometry in) {
			return in.isRectangle();
		}
	}
}
