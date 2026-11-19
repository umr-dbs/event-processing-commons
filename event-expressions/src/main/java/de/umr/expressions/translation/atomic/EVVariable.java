package de.umr.expressions.translation.atomic;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public final class EVVariable<T> implements EvaluableExpression<T> {
	
	private final int index;
	
	public EVVariable(int index) {
		this.index = index;
	}
	
	/**
	 * @{inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	@Override
	public final T eval(Event event) {
		return (T) event.get(index);
	}

	/**
	 * @{inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	@Override
	public final T eval(Event event, BoundVariables bindings) {
		return (T) event.get(index);
	}

	@SuppressWarnings("unchecked")
	@Override
	public final T eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return (T) event.get(index);
	}
}
