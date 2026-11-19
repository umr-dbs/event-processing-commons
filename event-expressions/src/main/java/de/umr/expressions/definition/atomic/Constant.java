package de.umr.expressions.definition.atomic;

import java.util.Objects;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * Implementation of a constant value
 * @author Michael Körber
 *
 * @param <T> the type of the value
 */
public abstract class Constant<T> implements Expression {
	
	/** The value */
	protected final T value;
	
	/** The JEPC data type */
	private final DataType type;
	
	/**
	 * @param value The value
	 * @param type The JEPC data type
	 */
	public Constant(T value, DataType type) {
		this.value = value;
		this.type = type;
	}
	
	/**
	 * @return The value
	 */
	public T getValue() {
		return value;
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
    public int getArity() {
        return 0;
    }
	
    /**
	 * @{inheritDoc}
	 */
	@Override
	public int getRequiredNumberOfPreviousEvents() {
		return 0;
	}

	/**
     * {@inheritDoc}
     */
    @Override
    public Expression getInput(int index) {
        throw new IndexOutOfBoundsException("Constant values have no inputs");
    }
    
    /**
	 * @{inheritDoc}
	 */
	@Override
	public void setInput(int index, Expression input) {
		throw new IndexOutOfBoundsException("Constant values have no inputs");
	}

	/**
     * {@inheritDoc}
     */
    @Override
    public DataType getDataType(EventSchema schema, Bindings bindings) {
        return type;
    }

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString() {
		return value == null ? "null" : value.toString();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Constant<?> constant = (Constant<?>) o;
		return Objects.equals(value, constant.value) &&
				type == constant.type;
	}

	@Override
	public int hashCode() {
		return Objects.hash(value, type);
	}

	@Override
	public int getId() {
		return Objects.hash(value, type);
	}

	@Override
	public boolean isPredicate() {
		return false;
	}
}
