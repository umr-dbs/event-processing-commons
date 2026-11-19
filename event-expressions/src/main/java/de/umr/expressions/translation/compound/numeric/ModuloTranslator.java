package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Modulo;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class ModuloTranslator extends Translator<Modulo, Number> {

	public ModuloTranslator() {
		super(Modulo.class, Number.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"%",
			2,
			(args) -> new Modulo(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected EvaluableExpression<? extends Number> process(Modulo in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
		DataType ldt = in.getInput(0).getDataType(schema, bindings);
		DataType rdt = in.getInput(1).getDataType(schema, bindings);
		DataType gct = DataType.getGCT(ldt,rdt);
		
		EvaluableExpression<? extends Number> l = translator.translate(in.getInput(0), Number.class, schema, bindings); 
		EvaluableExpression<? extends Number> r = translator.translate(in.getInput(1), Number.class, schema, bindings);
		
		switch ( gct ) {
			case BYTE:
				return new ByteImpl(l, r);
			case SHORT:
				return new ShortImpl(l, r);
			case INTEGER:
				return new IntImpl(l, r);
			case LONG:
				return new LongImpl(l, r);
			case FLOAT:
				return new FloatImpl(l, r);
			case DOUBLE: 
				return new DoubleImpl(l, r);
			default:
				throw new TranslatorException("Both input expressions must be numeric.");
		}
		
	}
	
	private static final class ByteImpl extends EVAbstractBinaryExpression<Number, Number, Byte> {
		public ByteImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Byte apply(Number l, Number r) {
			return (byte) (l.byteValue() % r.byteValue());
		}
	}
	
	private static final class ShortImpl extends EVAbstractBinaryExpression<Number, Number, Short> {
		public ShortImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Short apply(Number l, Number r) {
			return (short) (l.shortValue() % r.shortValue());
		}
	}
	
	private static final class IntImpl extends EVAbstractBinaryExpression<Number, Number, Integer> {
		public IntImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Integer apply(Number l, Number r) {
			return l.intValue() % r.intValue();
		}
	}
	
	private static final class LongImpl extends EVAbstractBinaryExpression<Number, Number, Long> {
		public LongImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Long apply(Number l, Number r) {
			return l.longValue() % r.longValue();
		}
	}
	
	private static final class FloatImpl extends EVAbstractBinaryExpression<Number, Number, Float> {
		public FloatImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Float apply(Number l, Number r) {
			return l.floatValue() % r.floatValue();
		}
	}
	
	private static final class DoubleImpl extends EVAbstractBinaryExpression<Number, Number, Double> {
		public DoubleImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Double apply(Number l, Number r) {
			return l.doubleValue() % r.doubleValue();
		}
	}
}
