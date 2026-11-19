package de.umr.expressions.translation.predicate;

import java.util.List;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.predicate.Unequal;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class UnEqualTranslator extends Translator<Unequal, Boolean> {

	public UnEqualTranslator() {
		super(Unequal.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			List.of("<>","!="), 
			2, 
			(args) -> new Unequal(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected EvaluableExpression<Boolean> process(Unequal in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		Expression l = in.getInput(0);
		Expression r = in.getInput(1);
		DataType lt = l.getDataType(schema, bindings);
		DataType rt = r.getDataType(schema, bindings);
		DataType gct = DataType.getGCT(lt, rt);

		if ( gct == DataType.BOOLEAN ) {
			EvaluableExpression<? extends Boolean> tl = translator.translate(l, Boolean.class, schema, bindings);
			EvaluableExpression<? extends Boolean> tr = translator.translate(r, Boolean.class, schema, bindings);
			return new BoolImpl(tl, tr);
		}
		else if (gct.isNumeric()) {
			EvaluableExpression<? extends Number> tl = translator.translate(l, Number.class, schema, bindings);
			EvaluableExpression<? extends Number> tr = translator.translate(r, Number.class, schema, bindings);
			switch ( gct ) {
				case BYTE: 
				case SHORT: 
				case INTEGER: return new IntImpl(tl, tr);
				case LONG: return new LongImpl(tl, tr);
				case FLOAT: return new FloatImpl(tl, tr);
				case DOUBLE: return new DoubleImpl(tl, tr);
				default:
			}
		} else if (gct == DataType.STRING) {
			EvaluableExpression<? extends String> tl = translator.translate(l, String.class, schema, bindings);
			EvaluableExpression<? extends String> tr = translator.translate(r, String.class, schema, bindings);
			return new StringImpl(tl, tr);
		} else if ( gct == DataType.GEOMETRY) {
			EvaluableExpression<? extends Geometry> tl = translator.translate(l, Geometry.class, schema, bindings);
			EvaluableExpression<? extends Geometry> tr = translator.translate(r, Geometry.class, schema, bindings);
			return  new GeoImpl(tl, tr);
		} 
		throw new IncompatibleTypeException("No implementation for Equal with input-types: " + lt + ", " + rt);
	}
	
	private static final class BoolImpl extends EVAbstractBinaryExpression<Boolean, Boolean, Boolean> {
		public BoolImpl(EvaluableExpression<? extends Boolean> left, EvaluableExpression<? extends Boolean> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Boolean l, Boolean r) {
			return l.booleanValue() != r.booleanValue();
		}
	}
	
	private static final class IntImpl extends EVAbstractBinaryExpression<Number, Number, Boolean> {
		public IntImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Number l, Number r) {
			return l.intValue() != r.intValue();
		}
	}
	
	private static final class LongImpl extends EVAbstractBinaryExpression<Number, Number, Boolean> {
		public LongImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Number l, Number r) {
			return l.longValue() != r.longValue();
		}
	}
	
	private static final class FloatImpl extends EVAbstractBinaryExpression<Number, Number, Boolean> {
		public FloatImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Number l, Number r) {
			return l.floatValue() != r.floatValue();
		}
	}
	
	private static final class DoubleImpl extends EVAbstractBinaryExpression<Number, Number, Boolean> {
		public DoubleImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Number l, Number r) {
			return l.doubleValue() != r.doubleValue();
		}
	}
	
	private static final class StringImpl extends EVAbstractBinaryExpression<String, String, Boolean> {
		public StringImpl(EvaluableExpression<? extends String> left, EvaluableExpression<? extends String> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(String l, String r) {
			return !l.equals(r);
		}
	}
	
	private static final class GeoImpl extends EVAbstractBinaryExpression<Geometry, Geometry, Boolean> {
		public GeoImpl(EvaluableExpression<? extends Geometry> left, EvaluableExpression<? extends Geometry> right) {
			super(left, right);
		}

		@Override
		protected Boolean apply(Geometry l, Geometry r) {
			return !l.equals(r);
		}
	}
}
