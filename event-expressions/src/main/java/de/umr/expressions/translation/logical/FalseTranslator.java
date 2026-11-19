package de.umr.expressions.translation.logical;

import java.util.List;

import org.kohsuke.MetaInfServices;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.logical.False;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.bindings.BoundVariables;

@MetaInfServices
public class FalseTranslator extends Translator<False, Boolean> {

	public FalseTranslator() {
		super(False.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"FALSE", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}
	
	@Override
	protected Impl process(False in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) {
		return new Impl();
	}
	
	private static final class Impl implements EvaluableExpression<Boolean> {
		@Override
		public Boolean eval(Event event) {
			return false;
		}

		@Override
		public Boolean eval(Event event, BoundVariables bindings) {
			return false;
		}

		@Override
		public Boolean eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
			return false;
		}
	}
}
