package de.umr.expressions.translation;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.stream.Collectors;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Binding;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.bindings.NoSuchVariableException;
import de.umr.expressions.translation.bindings.EVBinding;

public class ExpressionTranslator {
    
    public static final ExpressionTranslator INSTANCE = new ExpressionTranslator();
	
	private static class TranslatorMapping {
		
		private List<Translator<?,?>> translators = new ArrayList<>();
		
		
		public void add( Translator<?, ?> translator ) {
			translators.add(translator);
		}
		
		@SuppressWarnings("unchecked")
		public <TIN extends Expression,TOUT> Translator<TIN,TOUT> get( Class<TIN> inType, Class<TOUT> outType ) throws TranslatorException {
			for ( Translator<?,?> t : translators ) {
				if ( t.getInputType().isAssignableFrom(inType) && outType.isAssignableFrom(t.getOutputType()) )
					return (Translator<TIN, TOUT>) t;
			}
			throw new TranslatorException("No Translator found: " + inType + " --> " + outType );
		}
	}
	
	
	private final TranslatorMapping translators = new TranslatorMapping();
	
	@SuppressWarnings("rawtypes")
	public ExpressionTranslator() {
		ServiceLoader<Translator> tsl = ServiceLoader.load(Translator.class);
		for ( Translator<?,?> t : tsl ) {
			translators.add(t);
		}
	}
	
	public List<ExpressionDescription<? extends Expression>> getAvailableExpressions() {
		return translators.translators.stream().map(Translator::getDescription).collect(Collectors.toList());
	}
	
	public EVBinding translateVariableBinding( Binding in, EventSchema schema, Bindings bindings )  throws TranslatorException, IncompatibleTypeException {
	    try {
            return new EVBinding(in, schema, bindings);
        } catch (NoSuchVariableException e) {
            throw new TranslatorException("Variable not found!",e);
        }
	    catch (SchemaException e) {
			throw new TranslatorException("Error translating binding.",e);
		}
	}
	
	public <T> EvaluableExpression<? extends T> translate(Expression in, Class<T> desiredType, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException {
		try {
            return translators.get(in.getClass(), desiredType).translate(in, this, schema, bindings);
        } catch (NoSuchVariableException e) {
            throw new TranslatorException("Variable not found!",e);
        }
		catch (SchemaException e) {
			throw new TranslatorException("Error translating expression.",e);
		}
	}

}
