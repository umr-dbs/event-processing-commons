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
import de.umr.expressions.definition.predicate.spatial.SpatialEqualsNorm;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class SpatialEqualsNormTranslator extends Translator<SpatialEqualsNorm, Boolean> {

	public SpatialEqualsNormTranslator() {
		super(SpatialEqualsNorm.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_EQUALSNORM", 
			2, 
			(args) -> new SpatialEqualsNorm(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected EvaluableExpression<Boolean> process(SpatialEqualsNorm in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		Expression l = in.getInput(0);
		Expression r = in.getInput(1);
		DataType lt = l.getDataType(schema, bindings);
		DataType rt = r.getDataType(schema, bindings);
		DataType gct = DataType.getGCT(lt, rt);

		if (gct == DataType.GEOMETRY) {
			EvaluableExpression<? extends Geometry> tl = translator.translate(l, Geometry.class, schema, bindings);
			EvaluableExpression<? extends Geometry> tr = translator.translate(r, Geometry.class, schema, bindings);
			return new Impl(tl, tr);
		} else
			throw new IncompatibleTypeException("No implementation for Contains with input-types: " + lt  + " and " + rt);
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<Geometry, Geometry, Boolean> {
		public Impl(EvaluableExpression<? extends Geometry> left, EvaluableExpression<? extends Geometry> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Geometry l, Geometry r) {
			return l.equalsNorm(r);
		}
	}
}
