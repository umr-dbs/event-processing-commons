package de.umr.expressions.definition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Abstract implementation of an expression with homogeneous input types
 * @author Michael Körber
 */
public abstract class AbstractExpression implements Expression {
	
	/** The input expressions */
	private List<Expression> input;

	/**
	 * @param inputs the input-expressions
	 */
	public AbstractExpression(  Expression... inputs ) {
		this(Arrays.asList(inputs));
	}
	
	/**
	 * @param inputs the input-expressions
	 */
	public AbstractExpression(  List<Expression> inputs ) {
		this.input = new ArrayList<>(inputs);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int getArity() {
		return input.size();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Expression getInput(int index) {
		return input.get(index);
	}
	
	/**
	 * @{inheritDoc}
	 */
	@Override
	public void setInput(int index, Expression input) {
		this.input.set(index, input);
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public int getRequiredNumberOfPreviousEvents() {
		return 0;
	}
	
	protected final DataType ensureInputType(int input, DataType type, EventSchema schema, Bindings bindings) {
		DataType t = getInput(input).getDataType(schema, bindings);
		if ( t != type )
			throw new IncompatibleTypeException("Incompatible type on nput " + input + " of " + getClass().getSimpleName() + ". Expected: " + type + ", actual: " + t + ".");
		return t;
	}
	
	protected final DataType ensureNumericInputType(int input, EventSchema schema, Bindings bindings) {
		DataType t = getInput(input).getDataType(schema, bindings);
		if ( !t.isNumeric() )
			throw new IncompatibleTypeException("Incompatible type on nput " + input + " of " + getClass().getSimpleName() + ". Expected: numeric type, actual: " + t + ".");
		return t;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		if ( input.isEmpty() ) {
			return getClass().getSimpleName();
		}
		else {
			StringBuilder sb = new StringBuilder(getClass().getSimpleName());
			sb.append("(");
			for ( Expression i : input ) {
				sb.append(i).append(", ");
			}
			sb.delete(sb.length()-2, sb.length());
			sb.append(")");
			return sb.toString();
		}
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		Expression that = (Expression) o;
		
		if ( input.size() != that.getArity() )
			return false;
		
		for ( int i = 0; i < input.size(); i++ ) {
			if ( !input.get(i).equals(that.getInput(i)) )
				return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		return input != null ? input.hashCode() : 0;
	}

	protected Integer id = null;

	@Override
	public int getId() {
		if (id != null) {
			return id;
		}
		var result = Objects.hash(this.getClass());
		for (var child : input) {
			result += child.getId();
		}
		id = result;
		return result;
	}

	@Override
	public boolean isPredicate() {
		return true;
	}

	@Override
	public void setChildExpressions(List<Expression> children) {
		if (isPredicate() && !children.isEmpty()) {
			throw new RuntimeException("Can't set child expressions on predicate");
		} else {
			input = children;
		}
	}
}
