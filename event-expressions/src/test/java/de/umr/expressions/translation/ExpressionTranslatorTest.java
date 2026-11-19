package de.umr.expressions.translation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;

import de.umr.event.Event;
import de.umr.event.impl.SimpleEvent;
import de.umr.event.schema.Attribute;
import de.umr.event.schema.Attribute.DataType;
import de.umr.event.schema.EventSchema;
import de.umr.event.schema.IncompatibleTypeException;
import de.umr.event.schema.SchemaException;
import de.umr.expressions.definition.atomic.DoubleConstant;
import de.umr.expressions.definition.atomic.FloatConstant;
import de.umr.expressions.definition.atomic.IntConstant;
import de.umr.expressions.definition.atomic.LongConstant;
import de.umr.expressions.definition.atomic.PrevVariable;
import de.umr.expressions.definition.atomic.StringConstant;
import de.umr.expressions.definition.atomic.Variable;
import de.umr.expressions.definition.bindings.Bindings;
import de.umr.expressions.definition.compound.numeric.Add;
import de.umr.expressions.definition.compound.spatial.factory.SpatialLineProjection;
import de.umr.expressions.definition.compound.spatial.factory.SpatialMakePoint;
import de.umr.expressions.definition.compound.spatial.temporal.SpatialMakeTemporalLine;
import de.umr.expressions.definition.logical.And;
import de.umr.expressions.definition.logical.False;
import de.umr.expressions.definition.logical.Not;
import de.umr.expressions.definition.logical.Or;
import de.umr.expressions.definition.logical.True;
import de.umr.expressions.definition.predicate.Equal;
import de.umr.expressions.definition.predicate.Greater;
import de.umr.expressions.definition.predicate.GreaterEq;
import de.umr.expressions.definition.predicate.Less;
import de.umr.expressions.definition.predicate.LessEq;
import de.umr.expressions.definition.predicate.Unequal;
import de.umr.expressions.translation.bindings.BoundVariables;
import de.umr.expressions.translation.util.TemporalGeometry;

public class ExpressionTranslatorTest {

	ExpressionTranslator	t;
	EventSchema				schema;
	Event					event;
	BoundVariables			vars;

	@Before
	public void setUp() throws Exception {
		t = new ExpressionTranslator();
		schema = new EventSchema(new Attribute("A", DataType.BYTE), new Attribute("B", DataType.SHORT),
				new Attribute("C", DataType.INTEGER), new Attribute("D", DataType.LONG),
				new Attribute("E", DataType.FLOAT), new Attribute("F", DataType.DOUBLE),
				new Attribute("G", DataType.STRING), new Attribute("H", DataType.GEOMETRY),
				new Attribute("I", DataType.BOOLEAN));

		Object[] payload = { (byte) 42, (short) 42, 42, 42L, 42f, 42d, "42", null, true };
		event = new SimpleEvent(payload, 42, 43);
		vars = null;
	}

	@Test
	public void testTranslateIntConstant() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new IntConstant(42), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Integer);
		assertEquals(42, ev);
	}

	@Test
	public void testTranslateLongConstant() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new LongConstant(42L), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Long);
		assertEquals(42L, ev);
	}

	@Test
	public void testTranslateFloatConstant() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new FloatConstant(42f), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Float);
		assertEquals(42f, ev);
	}

	@Test
	public void testTranslateDoubleConstant() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new DoubleConstant(42d), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Double);
		assertEquals(42d, ev);
	}

	@Test
	public void testTranslateStringConstant() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends String> result = t.translate(new StringConstant("42"), String.class, schema, new Bindings());
		String ev = result.eval(event, null);
		assertEquals("42", ev);
	}

	/*
	 * FIELDS
	 */
	@Test
	public void testTranslateBoolField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Boolean> result = t.translate(new Variable("I"), Boolean.class, schema, new Bindings());
		Boolean ev = result.eval(event, null);
		assertTrue(ev);
	}

	@Test
	public void testTranslateByteField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("A"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Byte);
		assertEquals(42, ev.byteValue());
	}

	@Test
	public void testTranslateShortField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("B"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Short);
		assertEquals(42, ev.shortValue());
	}

	@Test
	public void testTranslateIntField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("C"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Integer);
		assertEquals(42, ev.intValue());
	}

	@Test
	public void testTranslateLongField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("D"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Long);
		assertEquals(42L, ev.longValue());
	}

	@Test
	public void testTranslateFloatField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("E"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Float);
		assertEquals(42f, ev.floatValue(), 0.01f);
	}

	@Test
	public void testTranslateDoubleField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new Variable("F"), Number.class, schema, new Bindings());
		Number ev = result.eval(event, null);
		assertTrue(ev instanceof Double);
		assertEquals(42d, ev.doubleValue(), 0.01d);
	}

	@Test
	public void testTranslateStringField() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends String> result = t.translate(new Variable("G"), String.class, schema, new Bindings());
		assertEquals("42", result.eval(event, null));
	}

	/*
	 * Predicates
	 */
	@Test
	public void testTranslateNumericLess() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNumericLessEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNumericGreater() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNumericGreaterEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNumericUnqueal() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNumericEqual() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new IntConstant(42), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new IntConstant(41), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new IntConstant(43), new IntConstant(42)), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	// String

	@Test
	public void testTranslateStringLess() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Less(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateStringLessEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new LessEq(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateStringGreater() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Greater(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateStringGreaterEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new GreaterEq(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateStringUnqueal() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Unequal(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateStringEqual() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new StringConstant("42"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new StringConstant("41"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(
					new Equal(new StringConstant("43"), new StringConstant("42")), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	// INCOMPATIBLE TYPES

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncLess() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new Less(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema, new Bindings());
	}

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncLessEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new LessEq(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema, new Bindings());
	}

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncGreater() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new Greater(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema,
				new Bindings());
	}

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncGreaterEq() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new GreaterEq(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema,
				new Bindings());
		fail("Not allowed to compare strings with numbers");
	}

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncUnqueal() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new Unequal(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema,
				new Bindings());
	}

	@Test(expected = IncompatibleTypeException.class)
	public void testTranslateIncEqual() throws IncompatibleTypeException, TranslatorException, SchemaException {
		t.translate(new Equal(new StringConstant("42"), new IntConstant(42)), Boolean.class, schema, new Bindings());
	}

	/*
	 * Bool
	 */
	@Test
	public void testTranslateAnd() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new And(new True(), new False()), Boolean.class, schema,
					new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new And(new False(), new True()), Boolean.class, schema,
					new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new And(new False(), new False()), Boolean.class, schema,
					new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new And(new True(), new True()), Boolean.class, schema,
					new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateOr() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Or(new True(), new False()), Boolean.class, schema,
					new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Or(new False(), new True()), Boolean.class, schema,
					new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Or(new False(), new False()), Boolean.class, schema,
					new Bindings());
			assertFalse(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Or(new True(), new True()), Boolean.class, schema,
					new Bindings());
			assertTrue(result.eval(event, vars));
		}
	}

	@Test
	public void testTranslateNot() throws IncompatibleTypeException, TranslatorException, SchemaException {
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Not(new False()), Boolean.class, schema, new Bindings());
			assertTrue(result.eval(event, vars));
		}
		{
			EvaluableExpression<? extends Boolean> result = t.translate(new Not(new True()), Boolean.class, schema, new Bindings());
			assertFalse(result.eval(event, vars));
		}
	}

	/*
	 * Arithmetic
	 */

	@Test
	public void testTranslateAdd() throws IncompatibleTypeException, TranslatorException, SchemaException {
		Add p = new Add(new IntConstant(20), new IntConstant(22));
		EvaluableExpression<? extends Number> result = t.translate(p, Number.class, schema, new Bindings());
		Number ev = result.eval(event, vars);
		assertTrue(ev instanceof Integer);
		assertEquals(42, ev);
	}

	/*
	 * Prev
	 */

	@Test
	public void testTranslateDoubleFieldPrev() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Number> result = t.translate(new PrevVariable("F", 5), Number.class, schema, new Bindings());
		List<Event> previousEvents = new ArrayList<>();
		for (int i = 0; i < 20; i++) {
			Object[] payload = { (byte) 42, (short) 42, 42, 42L, 42f, (double) i, "42", null, true };
			previousEvents.add(new SimpleEvent(payload, i, i + 1));
		}
		Number ev = result.eval(previousEvents, event, null);
		assertTrue(ev instanceof Double);
		assertEquals(15d, ev.doubleValue(), 0.01d);
	}

	@Test
	public void testTranslateStringFieldPrev() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends String> result = t.translate(new PrevVariable("G", 2), String.class, schema, new Bindings());
		List<Event> previousEvents = new ArrayList<>();
		for (int i = 0; i < 20; i++) {
			Object[] payload = { (byte) 42, (short) 42, 42, 42L, 42f, 42d, "" + i, null, true };
			previousEvents.add(new SimpleEvent(payload, i, i + 1));
		}
		assertEquals("18", result.eval(previousEvents, event, null));
	}

	@Test
	public void testTranslateBooleanFieldPrev() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Boolean> result = t.translate(new PrevVariable("I", 2), Boolean.class, schema, new Bindings());
		List<Event> previousEvents = new ArrayList<>();
		for (int i = 0; i < 20; i++) {
			Object[] payload = { (byte) 42, (short) 42, 42, 42L, 42f, 42d, "" + i, null, i % 2 == 1 };
			previousEvents.add(new SimpleEvent(payload, i, i + 1));
		}
		assertFalse(result.eval(previousEvents, event, null));
	}

	@Test
	public void testTranslateSpatialFieldPrev() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Geometry> result = t.translate(new PrevVariable("H", 2), Geometry.class, schema, new Bindings());
		List<Event> previousEvents = new ArrayList<>();
		GeometryFactory gf = new GeometryFactory();
		for (int i = 0; i < 20; i++) {
			Object[] payload = { (byte) 42, (short) 42, 42, 42L, 42f, 42d, "" + i, gf.createPoint(new Coordinate(i, i)),
					true };
			previousEvents.add(new SimpleEvent(payload, i, i + 1));
		}
		assertEquals(gf.createPoint(new Coordinate(18, 18)), result.eval(previousEvents, event, null));
	}

	/*
	 * PointCreator
	 */

	@Test
	public void testTranslatePointCreator() throws IncompatibleTypeException, TranslatorException, SchemaException {
		EvaluableExpression<? extends Geometry> result = t.translate(
				new SpatialMakePoint(new DoubleConstant(5.0), new IntConstant(3)), Point.class, schema, new Bindings());
		Geometry eval = result.eval(new SimpleEvent(new Object[] { 3.0 }, 0, 1));
		assertTrue(eval instanceof Point);
		assertEquals(5.0, eval.getCoordinate().x, 0.01d);
		assertEquals(3.0, eval.getCoordinate().y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinate().getZ()));
	}

	/*
	 * SpatialLineProjection
	 */

	@Test
	public void testTranslateSpatialLineProjectionConstants()
			throws IncompatibleTypeException, TranslatorException, SchemaException {
		SpatialLineProjection spatialLineProjection = new SpatialLineProjection(
				new SpatialMakePoint(new DoubleConstant(5.0), new IntConstant(3)),
				new SpatialMakePoint(new DoubleConstant(4.0), new IntConstant(1)));
		EvaluableExpression<? extends Geometry> result = t.translate(spatialLineProjection, LineString.class, schema, new Bindings());
		Geometry eval = result.eval(new SimpleEvent(new Object[] { 3.0 }, 0, 1));
		assertTrue(eval instanceof LineString);
		assertEquals(2, eval.getCoordinates().length);
		assertEquals(5.0, eval.getCoordinates()[0].x, 0.01d);
		assertEquals(3.0, eval.getCoordinates()[0].y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinates()[0].getZ()));
		assertEquals(4.0, eval.getCoordinates()[1].x, 0.01d);
		assertEquals(1.0, eval.getCoordinates()[1].y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinates()[1].getZ()));
	}

	@Test
	public void testTranslateSpatialLineProjectionEvents()
			throws IncompatibleTypeException, TranslatorException, SchemaException {
		SpatialLineProjection spatialLineProjection = new SpatialLineProjection(new Variable("LON"),
				new Variable("MISC"), new Variable("LAT"));
		EventSchema schema2 = new EventSchema(new Attribute("A", DataType.INTEGER),
				new Attribute("LON", DataType.GEOMETRY), new Attribute("LAT", DataType.GEOMETRY),
				new Attribute("MISC", DataType.GEOMETRY));
		EvaluableExpression<? extends Geometry> result = t.translate(spatialLineProjection, LineString.class, schema2, new Bindings());
		GeometryFactory gf = new GeometryFactory();
		Geometry eval = result.eval(new SimpleEvent(new Object[] { 3, gf.createPoint(new Coordinate(4, 8)),
				gf.createPoint(new Coordinate(1, 3)), gf.createPoint(new Coordinate(7, 2)) }, 0, 1));
		assertTrue(eval instanceof LineString);
		assertEquals(3, eval.getCoordinates().length);
		assertEquals(4.0, eval.getCoordinates()[0].x, 0.01d);
		assertEquals(8.0, eval.getCoordinates()[0].y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinates()[0].getZ()));
		assertEquals(7.0, eval.getCoordinates()[1].x, 0.01d);
		assertEquals(2.0, eval.getCoordinates()[1].y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinates()[1].getZ()));
		assertEquals(1.0, eval.getCoordinates()[2].x, 0.01d);
		assertEquals(3.0, eval.getCoordinates()[2].y, 0.01d);
		assertTrue(Double.isNaN(eval.getCoordinates()[2].getZ()));
	}

	/*
	 * TemporalLineCreator
	 */

	@Test
	public void testTranslateTemporalLineCreator()
			throws IncompatibleTypeException, TranslatorException, SchemaException {
		EventSchema schema2 = new EventSchema(new Attribute("A", DataType.INTEGER),
				new Attribute("GeoLatLon", DataType.GEOMETRY));
		EvaluableExpression<? extends Geometry> result = t.translate(
				new SpatialMakeTemporalLine(new Variable("GeoLatLon")), TemporalGeometry.class, schema2, new Bindings());
		GeometryFactory gf = new GeometryFactory();
		List<Event> previousEvents = new ArrayList<>();
		previousEvents.add(new SimpleEvent(new Object[] { 3, gf.createPoint(new Coordinate(1, 2)) }, 0, 1));
		previousEvents.add(new SimpleEvent(new Object[] { 4, gf.createPoint(new Coordinate(2, 3)) }, 1, 2));
		previousEvents.add(new SimpleEvent(new Object[] { 0, gf.createPoint(new Coordinate(0, 0)) }, 2, 3));
		previousEvents.add(new SimpleEvent(new Object[] { 8, gf.createPoint(new Coordinate(8, 8)) }, 3, 4));
		Geometry eval = result.eval(previousEvents,
				new SimpleEvent(new Object[] { 5, gf.createPoint(new Coordinate(4, 4)) }, 4, 5), new BoundVariables(0));
		assertTrue(eval instanceof TemporalGeometry);
		assertTrue(eval.getGeometryType().equals("LineString"));
		assertEquals(5, eval.getCoordinates().length);
		assertEquals(1.0, eval.getCoordinates()[0].x, 0.01d);
		assertEquals(2.0, eval.getCoordinates()[1].x, 0.01d);
		assertEquals(0.0, eval.getCoordinates()[2].x, 0.01d);
		assertEquals(8.0, eval.getCoordinates()[3].x, 0.01d);
		assertEquals(4.0, eval.getCoordinates()[4].x, 0.01d);
		assertEquals(2.0, eval.getCoordinates()[0].y, 0.01d);
		assertEquals(3.0, eval.getCoordinates()[1].y, 0.01d);
		assertEquals(0.0, eval.getCoordinates()[2].y, 0.01d);
		assertEquals(8.0, eval.getCoordinates()[3].y, 0.01d);
		assertEquals(4.0, eval.getCoordinates()[4].y, 0.01d);
		TemporalGeometry temporalGeometry = (TemporalGeometry) eval;
		assertEquals(5l, temporalGeometry.getTimestamps().length);
		assertEquals(0l, temporalGeometry.getTimestamps()[0]);
		assertEquals(1l, temporalGeometry.getTimestamps()[1]);
		assertEquals(2l, temporalGeometry.getTimestamps()[2]);
		assertEquals(3l, temporalGeometry.getTimestamps()[3]);
		assertEquals(4l, temporalGeometry.getTimestamps()[4]);
	}
}