package de.umr.expressions.definition.atomic;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Binding;
import de.umr.expressions.definition.bindings.Bindings;

import java.util.Objects;

/**
 * A variable referencing one of:
 * <ul>
 * <li>An event attribute</li>
 * <li>A variable bound while processing</li>
 * </ul>
 * @author Michael Körber
 *
 */
public class Variable implements Expression {
	
    /** The variable name */
	private final String name;

    /**
     * @param name The variable name
     */
	public Variable(String name) {
		this.name = name;
	}
	
	/**
	 * @return the name of this variable
	 */
	public String getName() {
		return name;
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
		throw new IndexOutOfBoundsException("Variables values have no inputs");
	}
	
	/**
	 * @{inheritDoc}
	 */
	@Override
	public void setInput(int index, Expression input) {
		throw new IndexOutOfBoundsException("Variables values have no inputs");
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
	    try {
	        return schema.byName(name).getType();
	    } catch ( SchemaException nsv ) {
	        Binding b = bindings.byName(name);
	        return b.getValue().getDataType(schema, bindings.without(b));
	    }
	}
	
	/**
     * {@inheritDoc}
     */
    public String toString() {
        return name;
    }

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		Variable variable = (Variable) o;

		return name != null ? name.equals(variable.name) : variable.name == null;
	}

	@Override
	public int hashCode() {
		return name != null ? name.hashCode() : 0;
	}

	@Override
	public int getId() {
		return Objects.hash(this);
	}

	@Override
	public boolean isPredicate() {
		return false;
	}
}
