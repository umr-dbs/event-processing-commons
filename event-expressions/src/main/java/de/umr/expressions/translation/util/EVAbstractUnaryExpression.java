package de.umr.expressions.translation.util;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public abstract class EVAbstractUnaryExpression<TIN,TOUT> implements EvaluableExpression<TOUT> {
	
	private final EvaluableExpression<? extends TIN> input;

	public EVAbstractUnaryExpression(EvaluableExpression<? extends TIN> input) {
		this.input = input;
	}
	
	@Override
	public final TOUT eval(Event event) {
		return apply(input.eval(event)); 
	}

	@Override
	public final TOUT eval(Event event, BoundVariables bindings) {
		return apply(input.eval(event, bindings));
	}

	@Override
	public final TOUT eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return apply(input.eval(previousEvents, event, bindings));
	}
	
	protected abstract TOUT apply(TIN in);
}
