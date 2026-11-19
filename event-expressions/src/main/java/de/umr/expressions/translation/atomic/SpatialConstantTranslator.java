/**
 * 
 */
package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.atomic.SpatialConstant;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;

@MetaInfServices
public class SpatialConstantTranslator extends Translator<SpatialConstant, Geometry> {

	public SpatialConstantTranslator() {
		super(SpatialConstant.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"SpatialConstant", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}

	@Override
	protected EvaluableConstant<Geometry> process(SpatialConstant in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException {
		return new EvaluableConstant<>(in.getValue());
	}
}
