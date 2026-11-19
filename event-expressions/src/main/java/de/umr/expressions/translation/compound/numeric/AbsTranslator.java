package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Abs;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class AbsTranslator extends Translator<Abs, Number> {

	public AbsTranslator() {
		super(Abs.class, Number.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ABS", 
			1, 
			(args) -> new Abs(args.get(0))) 
		);
	}

	@Override
	protected EvaluableExpression<? extends Number> process(Abs in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		DataType dt = in.getInput(0).getDataType(schema, bindings);
		EvaluableExpression<? extends Number> t = translator.translate(in.getInput(0), Number.class, schema, bindings);
		switch ( dt ) {
			case BYTE: return new ByteImpl(t);
			case SHORT: return new ShortImpl(t);
			case INTEGER: return new IntegerImpl(t);
			case LONG: return new LongImpl(t);
			case FLOAT: return new FloatImpl(t);
			case DOUBLE: return new DoubleImpl(t);
			default:
				throw new TranslatorException("Input expression must be numeric.");
		}
	}
	
	private static final class ByteImpl extends EVAbstractUnaryExpression<Number, Byte> {
		public ByteImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Byte apply(Number in) {
			return (byte)Math.abs(in.intValue());
		}
	}
	
	private static final class ShortImpl extends EVAbstractUnaryExpression<Number, Short> {
		public ShortImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Short apply(Number in) {
			return (short)Math.abs(in.intValue());
		}
	}
	
	private static final class IntegerImpl extends EVAbstractUnaryExpression<Number, Integer> {
		public IntegerImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Integer apply(Number in) {
			return Math.abs(in.intValue());
		}
	}
	
	private static final class LongImpl extends EVAbstractUnaryExpression<Number, Long> {
		public LongImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Long apply(Number in) {
			return Math.abs(in.longValue());
		}
	}
	
	private static final class FloatImpl extends EVAbstractUnaryExpression<Number, Float> {
		public FloatImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Float apply(Number in) {
			return Math.abs(in.floatValue());
		}
	}
	
	private static final class DoubleImpl extends EVAbstractUnaryExpression<Number, Double> {
		public DoubleImpl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Double apply(Number in) {
			return Math.abs(in.doubleValue());
		}
	}
}
