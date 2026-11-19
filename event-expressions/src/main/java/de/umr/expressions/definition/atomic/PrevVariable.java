package de.umr.expressions.definition.atomic;

import java.util.Objects;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Binding;
import de.umr.expressions.definition.bindings.Bindings;

/**
 * A prev variable referencing an event attribute
 */
public class PrevVariable implements Expression	 {

    /** The variable name */
    private final String name;

    /** The physical offset in the stream */
    private final int prev;

    /**
     * @param name The variable name
     */
    public PrevVariable(String name) {
    	this(name,1);
    }
    
    /**
     * @param name The variable name
     */
    public PrevVariable(String name, int prev) {
        this.name = name;
        this.prev = prev;
    }

    /**
     * @return the name of this variable
     */
    public String getName() {
        return name;
    }

    /**
     * @return the physical offset in the stream
     */
    public int getPrev() {
        return prev;
    }
    
    /**
	 * @{inheritDoc}
	 */
	@Override
	public int getRequiredNumberOfPreviousEvents() {
		return prev;
	}

    /**
     * {@inheritDoc}
     */
    @Override
    public int getArity() {
        return 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Expression getInput(int index) {
        throw new IndexOutOfBoundsException("Prev-Variables values have no inputs");
    }
    
    /**
	 * @{inheritDoc}
	 */
	@Override
	public void setInput(int index, Expression input) {
		throw new IndexOutOfBoundsException("Prev-Variables values have no inputs");
	}

	/**
     * {@inheritDoc}
     */
    @Override
    public Attribute.DataType getDataType(EventSchema schema, Bindings bindings) throws IncompatibleTypeException, SchemaException {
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
        return "PREV("+name+","+prev+")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PrevVariable that = (PrevVariable) o;
        return prev == that.prev &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, prev);
    }

    @Override
    public int getId() {
        return Objects.hash(name, prev);
    }

    @Override
    public boolean isPredicate() {
        return false;
    }
}
