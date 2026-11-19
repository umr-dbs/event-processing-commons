package de.umr.expressions.translation.atomic;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public final class EVBoundVariable<T> implements EvaluableExpression<T> {

	private final int index;

	public EVBoundVariable(int index) {
		this.index = index;
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public final T eval(Event event) {
		throw new IllegalArgumentException("Binding cannot be evaluated on events only.");
	}

	/**
	 * @{inheritDoc}
	 */
	@SuppressWarnings("unchecked")
	@Override
	public T eval(Event event, BoundVariables bindings) {
		return (T) bindings.get(index);
	}

	@SuppressWarnings("unchecked")
	@Override
	public T eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return (T) bindings.get(index);
	}
}
