package de.umr.expressions.translation.compound.spatial.temporal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;

import de.umr.event.Event;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.bindings.NoSuchVariableException;
import de.umr.expressions.definition.compound.spatial.temporal.SpatialMakeTemporalLine;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.bindings.BoundVariables;
import de.umr.expressions.translation.util.TemporalGeometry;
import de.umr.expressions.translation.util.TemporalGeometryFactory;

@MetaInfServices
public class SpatialMakeTemporalLineTranslator extends Translator<SpatialMakeTemporalLine, TemporalGeometry> {

    public SpatialMakeTemporalLineTranslator() {
        super(SpatialMakeTemporalLine.class, TemporalGeometry.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_MAKETEMPORALLINE",
			1,
			(args) -> new SpatialMakeTemporalLine(args.get(0))) 
		);
    }

    @Override
    protected Impl process(SpatialMakeTemporalLine in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, NoSuchVariableException, SchemaException {
        return new Impl(translator.translate(in.getInput(0), Geometry.class, schema, bindings));
    }

    private static final TemporalGeometryFactory GF = new TemporalGeometryFactory();
    
    private static final class Impl implements EvaluableExpression<TemporalGeometry> {

        private final EvaluableExpression<? extends Geometry> input;

        public Impl(EvaluableExpression<? extends Geometry> input) {
            this.input = input;
        }

        //TODO: This previousEvents thing feels like a dirty hack.
        // TODO: Use ArraySequence and -Factory
        @Override
        public TemporalGeometry eval(List<Event> previousEvents, Event event, BoundVariables bindings) {
            List<Coordinate> results = new ArrayList<>();
            long[] timestamps = new long[previousEvents.size()+1];
            int i = 0;
            for (Event previousEvent : previousEvents) {
                results.addAll(Arrays.asList(input.eval(previousEvent, bindings).getCoordinates()));
                timestamps[i++] = previousEvent.getT1();
            }
            results.addAll(Arrays.asList(input.eval(event, bindings).getCoordinates()));
            timestamps[i++] = event.getT1();
            return GF.createTemporalLineString(results.toArray(new Coordinate[results.size()]), timestamps);
        }
    }

}
