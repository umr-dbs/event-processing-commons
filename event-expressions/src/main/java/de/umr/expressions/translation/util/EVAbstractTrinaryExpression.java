package de.umr.expressions.translation.util;

import java.util.List;

import de.umr.event.Event;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.bindings.BoundVariables;

public abstract class EVAbstractTrinaryExpression<TIN1, TIN2, TIN3, TOUT> implements EvaluableExpression<TOUT> {

	private final EvaluableExpression<? extends TIN1>	in1;
	private final EvaluableExpression<? extends TIN2>	in2;
	private final EvaluableExpression<? extends TIN3>	in3;

	public EVAbstractTrinaryExpression(EvaluableExpression<? extends TIN1> in1, EvaluableExpression<? extends TIN2> in2,
			EvaluableExpression<? extends TIN3> in3) {
		this.in1 = in1;
		this.in2 = in2;
		this.in3 = in3;
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public final TOUT eval(Event event) {
		return apply(in1.eval(event), in2.eval(event), in3.eval(event));
	}

	@Override
	public final TOUT eval(Event event, BoundVariables bindings) {
		return apply(in1.eval(event, bindings), in2.eval(event, bindings), in3.eval(event, bindings));
	}

	@Override
	public final TOUT eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
		return apply(in1.eval(previousEvents, event, bindings), in2.eval(previousEvents, event, bindings),
				in3.eval(previousEvents, event, bindings));
	}

	protected abstract TOUT apply(TIN1 in1, TIN2 in2, TIN3 in3);
}
