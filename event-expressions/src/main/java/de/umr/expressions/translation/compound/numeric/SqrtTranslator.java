package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Sqrt;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SqrtTranslator extends Translator<Sqrt, Double> {

	public SqrtTranslator() {
		super(Sqrt.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"SQRT", 
			1, 
			(args) -> new Sqrt(args.get(0))) 
		);
	}

	@Override
	protected Impl process(Sqrt in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Number.class, schema, bindings));
	}

	private static final class Impl extends EVAbstractUnaryExpression<Number, Double> {

		public Impl(EvaluableExpression<? extends Number> input) {
			super(input);
		}

		@Override
		protected Double apply(Number in) {
			return Math.sqrt(in.doubleValue());
		}
	}

}
