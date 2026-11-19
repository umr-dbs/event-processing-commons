package de.umr.expressions.translation.predicate;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.predicate.Between;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractTrinaryExpression;

@MetaInfServices
public class BetweenTranslator extends Translator<Between, Boolean> {

	public BetweenTranslator() {
		super(Between.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"BETWEEN", 
			3, 
			(args) -> new Between(args.get(0),args.get(1),args.get(2))) 
		);
	}

	@Override
	protected EvaluableExpression<Boolean> process(Between in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		Expression v = in.getInput(0);
		Expression l = in.getInput(1);
		Expression u = in.getInput(2);

		DataType vt = l.getDataType(schema, bindings);
		DataType lt = l.getDataType(schema, bindings);
		DataType ut = u.getDataType(schema, bindings);

		DataType gct = DataType.getGCT(vt, DataType.getGCT(lt, ut));

		if ( gct.isNumeric() ) {
			EvaluableExpression<? extends Number> tv = translator.translate(v, Number.class, schema, bindings);
			EvaluableExpression<? extends Number> tl = translator.translate(l, Number.class, schema, bindings);
			EvaluableExpression<? extends Number> tu = translator.translate(u, Number.class, schema, bindings);
			switch ( gct ) {
				case BYTE: 
				case SHORT: 
				case INTEGER: return new IntImpl(tv, tl, tu);
				case LONG: return new LongImpl(tv, tl, tu);
				case FLOAT: return new FloatImpl(tv, tl, tu);
				case DOUBLE: return new DoubleImpl(tv, tl, tu);
				default:
			}
		}
		else if ( gct == DataType.STRING ) {
			EvaluableExpression<? extends String> tv = translator.translate(v, String.class, schema, bindings);
			EvaluableExpression<? extends String> tl = translator.translate(l, String.class, schema, bindings);
			EvaluableExpression<? extends String> tu = translator.translate(u, String.class, schema, bindings);
			return new StringImpl(tv, tl, tu);
		}
		throw new IncompatibleTypeException(
				"No implementation for Between with input-types: " + vt + ", " + lt + ", " + ut);
	}

	private static final class IntImpl extends EVAbstractTrinaryExpression<Number, Number, Number, Boolean> {
		public IntImpl(EvaluableExpression<? extends Number> value, EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(value, left, right);
		}

		@Override
		protected Boolean apply(Number v, Number l, Number r) {
			return l.intValue() <= v.intValue() && r.intValue() >= v.intValue();
		}
	}
	
	private static final class LongImpl extends EVAbstractTrinaryExpression<Number, Number, Number, Boolean> {
		public LongImpl(EvaluableExpression<? extends Number> value, EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(value, left, right);
		}

		@Override
		protected Boolean apply(Number v, Number l, Number r) {
			return l.longValue() <= v.longValue() && r.longValue() >= v.longValue();
		}
	}
	
	private static final class FloatImpl extends EVAbstractTrinaryExpression<Number, Number, Number, Boolean> {
		public FloatImpl(EvaluableExpression<? extends Number> value, EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(value, left, right);
		}

		@Override
		protected Boolean apply(Number v, Number l, Number r) {
			return l.floatValue() <= v.floatValue() && r.floatValue() >= v.floatValue();
		}
	}
	
	private static final class DoubleImpl extends EVAbstractTrinaryExpression<Number, Number, Number, Boolean> {
		public DoubleImpl(EvaluableExpression<? extends Number> value, EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(value, left, right);
		}

		@Override
		protected Boolean apply(Number v, Number l, Number r) {
			return l.doubleValue() <= v.doubleValue() && r.doubleValue() >= v.doubleValue();
		}
	}

	private static final class StringImpl extends EVAbstractTrinaryExpression<String, String, String, Boolean> {

		public StringImpl(EvaluableExpression<? extends String> value, EvaluableExpression<? extends String> left, EvaluableExpression<? extends String> right) {
			super(value, left, right);
		}

		@Override
		protected Boolean apply(String v, String l, String r) {
			return l.compareTo(v) <= 0 && r.compareTo(v) >= 0;
		}
	}
}
