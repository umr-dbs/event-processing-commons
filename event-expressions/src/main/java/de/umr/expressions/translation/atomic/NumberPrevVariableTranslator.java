package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.atomic.PrevVariable;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;

@MetaInfServices
public class NumberPrevVariableTranslator extends Translator<PrevVariable, Number> {

    public NumberPrevVariableTranslator() {
        super(PrevVariable.class, Number.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"NumberPrevVariable", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
    }

    @Override
    protected EvaluablePrevVariable<? extends Number> process(PrevVariable in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
        final int index = schema.getAttributeIndex(in.getName());
        Attribute.DataType type = schema.getAttribute(index).getType();
        
        if ( type.isNumeric() )
        	return new EvaluablePrevVariable<>(index, in.getPrev());
        else
            throw new TranslatorException("Not a numeric attribute: " + in.getName() );
    }
}
