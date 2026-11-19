package de.umr.expressions.translation.logical;

import java.util.List;

import org.kohsuke.MetaInfServices;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.logical.And;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.bindings.BoundVariables;

@MetaInfServices
public class AndTranslator extends Translator<And, Boolean> {

	public AndTranslator() {
		super(And.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"AND", 
			2, 
			(args) -> new And(args.get(0), args.get(1))) 
		);
	}
	
	@Override
	protected Impl process(And in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
		EvaluableExpression<? extends Boolean> left  = translator.translate(in.getInput(0), Boolean.class, schema, bindings);
		EvaluableExpression<? extends Boolean> right = translator.translate(in.getInput(1), Boolean.class, schema, bindings);
		return new Impl(left, right);
	}
	
	private static final class Impl implements EvaluableExpression<Boolean> {

		private final EvaluableExpression<? extends Boolean> left;

		private final EvaluableExpression<? extends Boolean> right;

		public Impl(EvaluableExpression<? extends Boolean> left, EvaluableExpression<? extends Boolean> right) {
			this.left = left;
			this.right = right;
		}
		
		@Override
		public Boolean eval(Event event) {
			return left.eval(event) && right.eval(event);
		}

		@Override
		public Boolean eval(Event event, BoundVariables bindings) {
			return left.eval(event, bindings) && right.eval(event, bindings);
		}

		@Override
		public Boolean eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
			return left.eval(previousEvents, event, bindings) && right.eval(previousEvents, event, bindings);
		}
	}
}
