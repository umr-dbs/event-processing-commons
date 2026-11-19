package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Divide;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class DivideTranslator extends Translator<Divide, Double> {

	public DivideTranslator() {
		super(Divide.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"/",
			2,
			(args) -> new Divide(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected Impl process(Divide in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(
			translator.translate(in.getInput(0), Number.class, schema, bindings), 
			translator.translate(in.getInput(1), Number.class, schema, bindings)
		);
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<Number, Number, Double> {
		public Impl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Double apply(Number l, Number r) {
			return l.doubleValue() / r.doubleValue();
		}
	}

}
