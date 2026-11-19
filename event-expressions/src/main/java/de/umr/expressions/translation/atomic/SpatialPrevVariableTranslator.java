package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.Attribute;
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
public class SpatialPrevVariableTranslator extends Translator<PrevVariable, Geometry> {

    public SpatialPrevVariableTranslator() {
        super(PrevVariable.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"SpatialPrevVariable", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
    }

    @Override
    protected EvaluablePrevVariable<? extends Geometry> process(PrevVariable in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
    	final int index = schema.getAttributeIndex(in.getName());
        Attribute.DataType type = schema.getAttribute(index).getType();

        if ( type == Attribute.DataType.GEOMETRY )
        	return new EvaluablePrevVariable<>(index, in.getPrev());
        else
            throw new TranslatorException("Not a geometry-variable: " + in.getName() );
    }
}
