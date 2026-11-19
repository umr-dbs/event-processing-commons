package de.umr.expressions.translation.atomic;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public final class EvaluablePrevVariable<T> implements EvaluableExpression<T> {

	
	private final int index;
    private final int prev;

	public EvaluablePrevVariable(int index, int prev) {
		this.index = index;
		this.prev = prev;
	}
	
	/**
	 * @{inheritDoc}
	 */
	@Override
	public T eval(Event event) {
		throw new UnsupportedOperationException("PREV variable evaluation only allowed with previous events presen.t");
	}

	@Override
    public final T eval(Event event, BoundVariables bindings) {
        throw new UnsupportedOperationException("PREV variable evaluation only allowed with previous events present.");
    }

    @SuppressWarnings("unchecked")
	@Override
    public T eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
        if(prev == 0)
            return (T) event.get(index);
        
        final int prevPointer = previousEvents.size()-prev;
        if(prevPointer < 0)
            throw new IllegalArgumentException("Not enough previous events for PREV predicate");
        return (T) previousEvents.get(prevPointer).get(index);
    }
}
