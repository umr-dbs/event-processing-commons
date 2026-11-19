/**
 * 
 */
package de.umr.expressions.translation.compound.spatial.geometric;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.geometric.SpatialGeometryCollection;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.bindings.BoundVariables;

@MetaInfServices
public class SpatialGeometryCollectionTranslator extends Translator<SpatialGeometryCollection, Geometry> {

	public SpatialGeometryCollectionTranslator() {
		super(SpatialGeometryCollection.class, Geometry.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_GEOMETRYCOLLECTION",
			-1,
			(args) -> new SpatialGeometryCollection(args)) 
		);
	}

	@Override
	protected Impl process(SpatialGeometryCollection in, ExpressionTranslator translator, EventSchema schema, Bindings bindings)
			throws TranslatorException, IncompatibleTypeException, SchemaException {
		List<EvaluableExpression<? extends Geometry>> translatedInputs = new ArrayList<>(in.getArity());
		for(int i=0; i < in.getArity(); i++){
			translatedInputs.add(translator.translate(in.getInput(i), Geometry.class, schema, bindings));
		}
		return new Impl(translatedInputs);
	}
	
	private static final class Impl implements EvaluableExpression<Geometry>{
		
		private static final GeometryFactory GF = new GeometryFactory();
		
		private final List<EvaluableExpression<? extends Geometry>> inputExpressions;
		
		public Impl(List<EvaluableExpression<? extends Geometry>> inputs)  {
			this.inputExpressions = inputs;
		}

		@Override
		public Geometry eval(Event event, BoundVariables bindings) {
			return eval(Collections.emptyList(), event,bindings); 
		}

		/**
		 * @{inheritDoc}
		 */
		@Override
		public Geometry eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
			
			
			return GF.createGeometryCollection(inputExpressions.stream()
				.map( ex -> ex.eval(previousEvents, event, bindings) )
				.toArray( l -> new Geometry[l])
			);
		}
	}

}
