package de.umr.expressions.translation.atomic;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public final class EvaluableConstant<T> implements EvaluableExpression<T> {

	private final T value;
	
	public EvaluableConstant(T value) {
		this.value = value;
	}
	
	
	@Override
	public T eval(Event event) {
		return value;
	}

	@Override
	public T eval(Event event, BoundVariables bindings) {
		return value;
	}

	@Override
	public T eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return value;
	}
}
