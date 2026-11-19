package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Sin;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SinTranslator extends Translator<Sin, Double> {

	public SinTranslator() {
		super(Sin.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"SIN", 
			1, 
			(args) -> new Sin(args.get(0))) 
		);
	}

	@Override
	protected Impl process(Sin in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Number.class, schema, bindings));
	}

	private static final class Impl extends EVAbstractUnaryExpression<Number, Double> {

		public Impl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Double apply(Number in) {
			return Math.sin(in.doubleValue());
		}
	}

}
