package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.atomic.PrevVariable;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;

@MetaInfServices
public class BooleanPrevVariableTranslator extends Translator<PrevVariable, Boolean> {

    public BooleanPrevVariableTranslator() {
        super(PrevVariable.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"BooleanPrevVariable", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
    }

    @Override
    protected EvaluablePrevVariable<Boolean> process(PrevVariable in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
        int index = schema.getAttributeIndex(in.getName());
        Attribute.DataType type = schema.getAttribute(index).getType();
        if ( type == DataType.BOOLEAN )
        	return new EvaluablePrevVariable<>(index, in.getPrev());
        else
        	throw new TranslatorException("Not a boolean attribute: " + in.getName() );        	
    }
}
