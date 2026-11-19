package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.atomic.ShortConstant;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;

@MetaInfServices
public class ShortConstantTranslator extends Translator<ShortConstant, Short> {

	public ShortConstantTranslator() {
		super(ShortConstant.class, Short.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"ShortConstant", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}

	@Override
	protected EvaluableConstant<Short> process(ShortConstant in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException {
		return new EvaluableConstant<>(in.getValue());
	}
}
