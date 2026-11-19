package de.umr.expressions.translation.predicate.string;

import org.kohsuke.MetaInfServices;

import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.expressions.definition.Expression;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.bindings.NoSuchVariableException;
import de.umr.expressions.definition.predicate.string.Like;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class LikeTranslator  extends Translator<Like, Boolean> {

	public LikeTranslator() {
		super(Like.class, Boolean.class, new ExpressionDescription<>(
			LanguageIntegration.NATIVE, 
			"LIKE", 
			2, 
			(args) -> new Like(args.get(0),args.get(1))) 
		);
	}

	@Override
	protected EvaluableExpression<Boolean> process(Like in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, NoSuchVariableException {
		Expression l = in.getInput(0);
		Expression r = in.getInput(1);
		DataType lt = l.getDataType(schema, bindings);
		DataType rt = r.getDataType(schema, bindings);

		DataType gct = DataType.getGCT(lt, rt);

		if (gct == DataType.STRING) {
			EvaluableExpression<? extends String> tl = translator.translate(l, String.class, schema, bindings);
			EvaluableExpression<? extends String> tr = translator.translate(r, String.class, schema, bindings);
			return new Impl(tl, tr);
		} else
			throw new IncompatibleTypeException("No implementation for Equal with input-types: " + lt + ", " + rt);
	}
	
	
	private static final class Impl extends EVAbstractBinaryExpression<String, String, Boolean> {

		public Impl(EvaluableExpression<? extends String> left, EvaluableExpression<? extends String> right) {
			super(left, right);
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Boolean apply(String in, String regex) {
			return in.matches(regex
					.replace("\\", "\\\\") //escape special java chars 
					.replace(".", "\\.").replace("^", "\\^")
					.replace("$", "\\$").replace("|", "\\|")
					.replace("{", "\\{").replace("}", "\\}")
					.replaceAll("(?<!!)%", ".*") //replace % with .* (but not !%)
					.replaceAll("(?<!!)_", ".") //replace _ with . (but not !_)
					.replace("!%", "%")
					.replace("!_","_"));
		}

	}
	
}

