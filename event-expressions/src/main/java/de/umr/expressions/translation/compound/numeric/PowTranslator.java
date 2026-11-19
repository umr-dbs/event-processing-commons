package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Pow;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class PowTranslator extends Translator<Pow, Number> {

	public PowTranslator() {
		super(Pow.class, Number.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"POW", 
			2, 
			(args) -> new Pow(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected EvaluableExpression<? extends Number> process(Pow in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		DataType ldt = in.getInput(0).getDataType(schema, bindings);
		DataType rdt = in.getInput(1).getDataType(schema, bindings);
		DataType gct = DataType.getGCT(ldt,rdt);
		
		EvaluableExpression<? extends Number> l = translator.translate(in.getInput(0), Number.class, schema, bindings); 
		EvaluableExpression<? extends Number> r = translator.translate(in.getInput(1), Number.class, schema, bindings);
		
		switch (gct) {
			case BYTE:
			case SHORT:
			case INTEGER:
			case LONG:
				return new LongImpl(l, r);
			case FLOAT:
			case DOUBLE:
				return new DoubleImpl(l, r);
			default:
				throw new TranslatorException("Both input expressions must be numeric.");
		}
		
	}

	private static final class LongImpl extends EVAbstractBinaryExpression<Number, Number, Long> {

		public LongImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Long apply(Number l, Number r) {
			return (long) Math.pow(l.doubleValue(), r.doubleValue());
		}
	}
	
	private static final class DoubleImpl extends EVAbstractBinaryExpression<Number, Number, Double> {

		public DoubleImpl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
			super(left, right);
		}

		@Override
		protected Double apply(Number l, Number r) {
			return Math.pow(l.doubleValue(), r.doubleValue());
		}
	}

}
