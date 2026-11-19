package de.umr.expressions.translation;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.bindings.NoSuchVariableException;

public abstract class Translator<TIN extends Expression, TOUT> {
	
	private final Class<TIN> inputType;
	private final Class<? extends TOUT> outputType;
	private final ExpressionDescription<TIN> description;
	
	protected Translator(Class<TIN> inputType, Class<? extends TOUT> outputType, ExpressionDescription<TIN> description) {
		this.inputType = inputType;
		this.outputType = outputType;
		this.description = description;
	}
	
	public final Class<TIN> getInputType() {
		return inputType;
	}
	
	public final Class<? extends TOUT> getOutputType() {
		return outputType;
	}
	
	public final ExpressionDescription<TIN> getDescription() {
		return description;
	}
	
	public final EvaluableExpression<? extends TOUT> translate( Expression in, ExpressionTranslator translator, EventSchema schema, Bindings bindings ) throws TranslatorException, IncompatibleTypeException, NoSuchVariableException, SchemaException {
		if ( inputType.isAssignableFrom(in.getClass()) ) {
			return process(inputType.cast(in), translator, schema, bindings);
		}
		else 
			throw new TranslatorException("Illegal input \"" + in.getClass() + " given to translator: " + getClass() );
	}
	
	protected abstract EvaluableExpression<? extends TOUT> process( TIN in, ExpressionTranslator translator, EventSchema schema, Bindings bindings ) throws TranslatorException, IncompatibleTypeException, NoSuchVariableException, SchemaException;
	
	@Override
	public String toString() {
		return getClass().getName() + ": " + inputType.getName() + " --> " + outputType.getName();
	}
}
