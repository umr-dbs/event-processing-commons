package de.umr.expressions.translation.bindings;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Binding;
import de.umr.expressions.definition.bindings.Binding.BindingTime;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.TranslatorException;

public class EVBinding {
	
	private final String name;
	
	private final BindingTime bindingTime;

	private final EvaluableExpression<?> expression;

	public EVBinding(Binding b, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		this(b.getName(), b.getBindingTime(), b.getValue(), schema, bindings);
	}
	
	public EVBinding(String name, BindingTime bindingTime, Expression expr, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		this.name = name;
		this.bindingTime = bindingTime;
		DataType dt = expr.getDataType(schema, bindings);
		Class<?> clazz = dt.isNumeric() ? Number.class : dt.getJavaType();
		this.expression = ExpressionTranslator.INSTANCE.translate(expr, clazz, schema, bindings);
	}
	
	/**
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @return the bindingTime
	 */
	public BindingTime getBindingTime() {
		return this.bindingTime;
	}

	/**
	 * @return the expression
	 */
	public EvaluableExpression<?> getExpression() {
		return expression;
	}
}
