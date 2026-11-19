/**
 * 
 */
package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.atomic.Variable;
import de.umr.expressions.definition.bindings.Binding;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;

@MetaInfServices
public class SpatialVariableTranslator extends Translator<Variable,Geometry> {

	public SpatialVariableTranslator() {
		super(Variable.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"SpatialVariable", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}

	@Override
	protected EvaluableExpression<? extends Geometry> process(Variable in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, SchemaException {
		
		int index = -1;
		DataType type = null;
		boolean isBinding = false;
		
		try {
			index = schema.getAttributeIndex(in.getName());
			type  = schema.getAttribute(index).getType();
		} catch ( SchemaException se ) {
			Binding b = bindings.byName(in.getName());
			index = bindings.indexOf(b.getName());
			type  = b.getValue().getDataType(schema, bindings.without(b));
			isBinding = true;
		}
		
		if ( type == DataType.GEOMETRY )
			return isBinding ? new EVBoundVariable<>(index) : new EVVariable<>(index);
		else
			throw new TranslatorException("Not a Geometry-variable: " + in.getName() );
	}
}

