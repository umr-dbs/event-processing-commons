package de.umr.expressions.translation.atomic;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.expressions.definition.atomic.LongConstant;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;

@MetaInfServices
public class LongConstantTranslator extends Translator<LongConstant, Long> {

	public LongConstantTranslator() {
		super(LongConstant.class, Long.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"LongConstant", 
			0, 
			(l) -> {throw new UnsupportedOperationException();}) 
		);
	}

	@Override
	protected EvaluableConstant<Long> process(LongConstant in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException {
		return new EvaluableConstant<>(in.getValue());
	}
}
