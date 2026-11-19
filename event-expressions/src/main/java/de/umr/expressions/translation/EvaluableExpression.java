package de.umr.expressions.translation;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.bindings.BoundVariables;

public interface EvaluableExpression<T> {
	
	default T eval( Event event ) {
		return eval( List.of(), event, BoundVariables.EMPTY);
	}
	
	default T eval( Event event, BoundVariables bindings ) {
		return eval( List.of(), event, bindings );
	}
	
	T eval( List<Event> previousEvents, Event event, BoundVariables bindings );
}
