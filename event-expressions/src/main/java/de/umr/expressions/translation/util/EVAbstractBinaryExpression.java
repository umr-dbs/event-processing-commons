package de.umr.expressions.translation.util;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public abstract class EVAbstractBinaryExpression<TIN1,TIN2,TOUT> implements EvaluableExpression<TOUT> {
	
	private final EvaluableExpression<? extends TIN1> left;
	private final EvaluableExpression<? extends TIN2> right;

	public EVAbstractBinaryExpression(EvaluableExpression<? extends TIN1> left, EvaluableExpression<? extends TIN2> right) {
		this.left = left;
		this.right = right;
	}

	@Override
	public final TOUT eval(Event event) {
		return apply(left.eval(event, BoundVariables.EMPTY), right.eval(event, BoundVariables.EMPTY)); 
	}

	@Override
	public final TOUT eval(Event event, BoundVariables bindings) {
		return apply(left.eval(event, bindings), right.eval(event, bindings)); 
	}

	@Override
	public final TOUT eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return apply(left.eval(previousEvents, event, bindings), right.eval(previousEvents, event, bindings));
	}
	
	protected abstract TOUT apply(TIN1 l, TIN2 r);
}
