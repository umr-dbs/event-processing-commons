package de.umr.expressions.translation.compound.spatial.factory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.spatial.factory.SpatialLineProjection;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.bindings.BoundVariables;

@MetaInfServices
public class SpatialLineProjectionTranslator extends Translator<SpatialLineProjection, LineString> {

    public SpatialLineProjectionTranslator() {
        super(SpatialLineProjection.class, LineString.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_LINEPROJECTION",
			-1,
			(args) -> new SpatialLineProjection(args)) 
		);
    }

    @Override
    protected Impl process(SpatialLineProjection in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, SchemaException {
        List<EvaluableExpression<? extends Geometry>> input = new ArrayList<>();
        for (int i = 0; i < in.getArity(); i++) {
            input.add(translator.translate(in.getInput(i), Geometry.class, schema, bindings));
        }
        return new Impl(input);
    }

    private final class Impl implements EvaluableExpression<LineString> {

        private final List<EvaluableExpression<? extends Geometry>> input;

        public Impl(List<EvaluableExpression<? extends Geometry>> input) {
            this.input = input;
        }

        @Override
        public LineString eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
            GeometryFactory geometryFactory = new GeometryFactory();
            List<Coordinate> results = new ArrayList<>();
            for (EvaluableExpression<? extends Geometry> in : input) {
                results.addAll(Arrays.asList(in.eval(previousEvents, event, bindings).getCoordinates()));
            }
            return geometryFactory.createLineString(results.toArray(new Coordinate[results.size()]));
        }
    }
    
}
