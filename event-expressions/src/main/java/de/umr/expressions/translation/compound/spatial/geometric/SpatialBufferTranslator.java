/**
 * 
 */
package de.umr.expressions.translation.compound.spatial.geometric;

import java.util.Arrays;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.operation.buffer.BufferOp;
import org.locationtech.jts.operation.buffer.BufferParameters;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.geometric.SpatialBuffer;
import de.umr.expressions.definition.compound.spatial.geometric.SpatialBuffer.CapStyle;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractUnaryExpression;

@MetaInfServices
public class SpatialBufferTranslator extends Translator<SpatialBuffer, Geometry> {

	public SpatialBufferTranslator() {
		super(SpatialBuffer.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_BUFFER",
			3,
			(args) -> { 
				// Evaluate int constant
				double dist;
				CapStyle cs;
				try {
					dist = ExpressionTranslator.INSTANCE.translate( args.get(1), Number.class, null, null )
						.eval(null).doubleValue();
				}
				catch ( IllegalArgumentException | TranslatorException ex) {
					throw new IncompatibleTypeException("Argument 2 of ST_BUFFER must be a constant number expression."); 
				}
				try {
					cs = CapStyle.valueOf(ExpressionTranslator.INSTANCE.translate(args.get(2),String.class,null,null)
							.eval(null).toUpperCase());
				}
				catch ( IllegalArgumentException | TranslatorException ex) {
					throw new IncompatibleTypeException("Argument 3 of ST_BUFFER must be one of " + Arrays.toString(CapStyle.values()) + "."); 
				}
				return new SpatialBuffer(args.get(0),dist, cs); 
			})
		);
	}

	@Override
	protected Impl process(SpatialBuffer in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings), in.getDistance(), in.getCapStyle());
	}
	
	private static final class Impl extends EVAbstractUnaryExpression<Geometry, Geometry> {
		
		/** The CapStyle */
		private final BufferParameters params;

		/** The buffer's distance */
		private final double distance;

		public Impl(EvaluableExpression<? extends Geometry> input, final double distance, final CapStyle capStyle)  {
			super(input );
			this.distance = distance;
			this.params = new BufferParameters();
			this.params.setEndCapStyle(capStyle.jtsValue);
			
		}

		@Override
		protected Geometry apply(Geometry in) {
			return BufferOp.bufferOp(in, distance, params);
		}
	}
}

