package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.ATan;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class ATanTranslator extends Translator<ATan, Double> {

	public ATanTranslator() {
		super(ATan.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ATAN", 
			1, 
			(args) -> new ATan(args.get(0))) 
		);
	}

	@Override
	protected Impl process(ATan in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Number.class, schema, bindings));
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Number, Double> {
		public Impl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Double apply(Number in) {
			return Math.atan(in.doubleValue());
		}
	}
}
