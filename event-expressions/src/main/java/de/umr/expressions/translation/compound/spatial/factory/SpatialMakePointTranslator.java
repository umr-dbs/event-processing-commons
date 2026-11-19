package de.umr.expressions.translation.compound.spatial.factory;

import org.kohsuke.MetaInfServices;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;

import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.bindings.NoSuchVariableException;
import de.umr.expressions.definition.compound.spatial.factory.SpatialMakePoint;
import de.umr.expressions.translation.EvaluableExpression;
import de.umr.expressions.translation.ExpressionDescription;
import de.umr.expressions.translation.ExpressionDescription.LanguageIntegration;
import de.umr.expressions.translation.ExpressionTranslator;
import de.umr.expressions.translation.Translator;
import de.umr.expressions.translation.TranslatorException;
import de.umr.expressions.translation.util.EVAbstractBinaryExpression;

@MetaInfServices
public class SpatialMakePointTranslator extends Translator<SpatialMakePoint, Point> {

    public SpatialMakePointTranslator() {
        super(SpatialMakePoint.class, Point.class, new ExpressionDescription<>(
			LanguageIntegration.BY_NAME, 
			"ST_MAKEPOINT",
			2,
			(args) -> new SpatialMakePoint(args.get(0),args.get(1))) 
		);
    }

    @Override
    protected Impl process(SpatialMakePoint in, ExpressionTranslator translator, EventSchema schema, Bindings bindings) throws TranslatorException, IncompatibleTypeException, NoSuchVariableException, SchemaException {
        return new Impl(
                translator.translate(in.getInput(0), Number.class, schema, bindings),
                translator.translate(in.getInput(1), Number.class, schema, bindings));
    }
    
    private static final GeometryFactory GF = new GeometryFactory();
    
    private static final class Impl extends EVAbstractBinaryExpression<Number, Number, Point> {

        public Impl(EvaluableExpression<? extends Number> left, EvaluableExpression<? extends Number> right) {
            super(left, right);
        }

		/**
		 * @{inheritDoc}
		 */
		@Override
		protected Point apply(Number l, Number r) {
			return GF.createPoint(new Coordinate(l.doubleValue(),r.doubleValue()));
		}

    }

}
