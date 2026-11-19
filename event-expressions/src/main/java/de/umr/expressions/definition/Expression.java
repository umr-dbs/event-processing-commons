package de.umr.expressions.definition;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.bindings.Bindings;

import java.util.LinkedList;
import java.util.List;

/**
 * Interface for any expression used in JEPC.
 * @author Michael Körber
 *
 */
/**
 * 
 */
public interface Expression {
	
	default int getMaximumRequiredNumberOfPreviousEvents() {
		int result = 0;
		for ( int i = 0; i < getArity(); i++ ) {
			result = Math.max(result, getInput(i).getMaximumRequiredNumberOfPreviousEvents());
		}
		return result + getRequiredNumberOfPreviousEvents();
	}
	
	int getRequiredNumberOfPreviousEvents();

	/**
	 * @return the arity of this expression
	 */
	int getArity();
	
	/**
	 * @param index the index of the child-expression
	 * @return The index-th child-expression 
	 */
	Expression getInput(int index);
	
	/**
	 * Sets the i-th input expression
	 * @param index the index of the input
	 * @param input the new input expression
	 */
	void setInput(int index, Expression input);
	
	/**
	 * @param schema
	 * @param bindings
	 * @return The data type of this expression computed from the given schema and bindings.
	 */
	DataType getDataType(EventSchema schema, Bindings bindings);

	/**
	 * Creates an ID of an expression such that it has the following characteristics:
	 * - different expressions yield different IDs
	 * - the same expressions yield the same ID despite different java class instances
	 * - logical expressions (and, not, ...) yield IDs that depend on their child IDs
	 * - commutative logical expressions (and, or, xor, ...) yield the same ID despite different input orders
	 *
	 * @return The hash associated with the expression.
	 */
	int getId();

	/**
	 * @return `true` if the expression represents a predicate, `false` if it is a composite of other expressions
	 */
	boolean isPredicate();

	default List<Expression> getChildExpressions() {
		if (isPredicate()) {
			return List.of();
		}
		var result = new LinkedList<Expression>();
		int arity = getArity();
		for (int i = 0; i < arity; i++) {
			var child = getInput(i);
			result.add(child);
		}
		return result;
	}

	default void setChildExpressions(List<Expression> children) {
		throw new RuntimeException("Setting child expressions not implemented on: " + this.getClass());
	}
}
