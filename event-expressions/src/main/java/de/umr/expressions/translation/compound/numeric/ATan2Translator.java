package de.umr.expressions.translation.compound.numeric;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.ATan2;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class ATan2Translator extends Translator<ATan2, Double> {

	public ATan2Translator() {
		super(ATan2.class, Double.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ATAN2", 
			2, 
			(args) -> new ATan2(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected Impl process(ATan2 in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(
			translator.translate(in.getInput(0), Number.class, schema, bindings), 
			translator.translate(in.getInput(1), Number.class, schema, bindings)
		);
				
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<Number, Number, Double> {
		public Impl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right)  {
			super( left, right );
		}

		@Override
		protected Double apply(Number l, Number r) {
			return Math.atan2(l.doubleValue(), r.doubleValue());
		}
	}
	
}
