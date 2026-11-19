package de.umr.expressions.translation.logical;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.logical.Not;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class NotTranslator extends Translator<Not, Boolean> {

	public NotTranslator() {
		super(Not.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"NOT", 
			1, 
			(args) -> new Not(args.get(0))) 
		);
	}
	
	@Override
	protected Impl process(Not in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
		EvaluableExpression<? extends Boolean> evin = translator.translate(in.getInput(0), Boolean.class, schema, bindings);
		return new Impl(evin);
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Boolean, Boolean> {
		public Impl(EvaluableExpression<? extends Boolean> input) {
			super(input);
		}

		@Override
		protected Boolean apply(Boolean in) {
			return !in;
		}
	}
}
