package de.umr.expressions.translation.logical;

import java.util.List;

import org.kohsuke.MetaInfServices;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.logical.True;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.bindings.BoundVariables;

@MetaInfServices
public class TrueTranslator extends Translator<True, Boolean> {

	public TrueTranslator() {
		super(True.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"TRUE", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}
	
	@Override
	protected Impl process(True in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) {
		return new Impl();
	}
	
	private static final class Impl implements EvaluableExpression<Boolean> {
		
		@Override
		public Boolean eval(Event event) {
			return true;
		}

		@Override
		public Boolean eval(Event event, BoundVariables bindings) {
			return true;
		}

		@Override
		public Boolean eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
			return true;
		}
	}
}
