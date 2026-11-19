package de.umr.expressions.definition;

import de.umr.expressions.definition.atomic.Variable;
import de.umr.expressions.definition.logical.And;
import de.umr.expressions.definition.logical.Not;
import de.umr.expressions.definition.logical.Or;
import de.umr.expressions.definition.predicate.Greater;
import junit.framework.TestCase;
import org.junit.Assert;

public class ExpressionIdTest extends TestCase {
    public void testIdCommutativity() {
        Greater predicate1 = new Greater(new Variable("a"), new Variable("b"));
        Greater predicate2 = new Greater(new Variable("c"), new Variable("b"));
        And and = new And(predicate1, predicate2);
        Or or = new Or(predicate1, predicate2);
        Or orReversed = new Or(predicate1, predicate2);
        And andReversed = new And(predicate2, predicate1);
        And andDifferent = new And(predicate1, predicate1);

        Assert.assertNotEquals(predicate1, predicate2);
        Assert.assertNotEquals(or.getId(), and.getId());
        Assert.assertEquals(or.getId(), orReversed.getId());
        Assert.assertEquals(and.getId(), andReversed.getId());
        Assert.assertNotEquals(and.getId(), andDifferent.getId());
    }

    public void testSingleChildExpression() {
        Greater predicate1 = new Greater(new Variable("a"), new Variable("b"));
        And and = new And(predicate1);

        Assert.assertNotEquals(and.getId(), predicate1.getId());
    }

    public void testNegation() {
        Greater predicate1 = new Greater(new Variable("a"), new Variable("b"));
        Not notPredicate1 = new Not(predicate1);

        Assert.assertNotEquals(predicate1.getId(), notPredicate1.getId());
    }
}