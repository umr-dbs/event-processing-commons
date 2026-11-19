/**
 * 
 */
package de.umr.expressions.translation.compound.string;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.string.StringConcatenate;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class ConcatenateTranslator  extends Translator<StringConcatenate,String> {

	public ConcatenateTranslator() {
		super(StringConcatenate.class, String.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"CONCAT",
			2,
			(args) -> new StringConcatenate(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected Impl process(StringConcatenate in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, SchemaException, IncompatibleTypeException {
		return new Impl(
				translator.translate(in.getInput(0), String.class, schema, bindings), 
				translator.translate(in.getInput(1), String.class, schema, bindings));
	}
	
	private static final class Impl extends EVAbstractBinaryExpression<String, String, String> {
		public Impl(EvaluableExpression<? extends String> left, EvaluableExpression<? extends String> right) {
			super(left, right );
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected String apply(String l, String r) {
			return l + r;
		}
	}

}
