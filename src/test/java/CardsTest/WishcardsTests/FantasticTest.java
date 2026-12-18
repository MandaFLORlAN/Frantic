package CardsTest.WishcardsTests;

import Cards.Wishcards.Fantastic;
import Enums.Color;
import TestHelper.TestCaseProvider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FantasticTest {
    static Fantastic f1 = new Fantastic();
    static Fantastic f2 = new Fantastic();
    static Fantastic f3 = new Fantastic();
    static Fantastic f4 = new Fantastic();

    @BeforeEach
    public void setup() {
        f1 = new Fantastic();
        f1.executeFantasticWish(TestCaseProvider.threeCards());

        f2 = new Fantastic();
        f2.executeFantasticWish(TestCaseProvider.fiveCards());

        f3 = new Fantastic();
        f3.executeFantasticWish(TestCaseProvider.tenCards());

        f4 = new Fantastic();
        f4.executeFantasticWish(TestCaseProvider.hasAll());

    }

    @Test
    public void constructorTest() {
        assertNull(new Fantastic().getColor());
        assertEquals("Fantastic", new Fantastic().getName());
        assertEquals(0, new Fantastic().getNumber());
    }

    @Test
    public void testExecuteFantasticWish() {
        assertEquals(null, f1.getColor());
        assertEquals(9, f1.getNumber());

        assertEquals(Color.PURPLE, f2.getColor());
        assertEquals(0, f2.getNumber());

        assertEquals(null, f3.getColor());
        assertEquals(8, f3.getNumber());

        assertEquals(Color.GREEN, f4.getColor());
        assertEquals(0, f4.getNumber());
    }

    @Test
    public void testResetFantasticWish() {
        f1.reset();
        assertEquals(null, f1.getColor());
        assertEquals(0, f1.getNumber());
        f2.reset();
        assertEquals(null, f2.getColor());
        assertEquals(0, f2.getNumber());
    }

    @Test
    public void testIsPlayable() {
        assertTrue(f1.isPlayable(TestCaseProvider.getGreenEightState(), null));
        assertTrue(f2.isPlayable(TestCaseProvider.getZeroState(), null));
        assertTrue(f3.isPlayable(TestCaseProvider.getNullState(), null));
    }

    @Test
    public void testToString() {
        assertEquals("Fantastic", new Fantastic().toString());
        assertEquals("Fantastic: 9", f1.toString());
        assertEquals("Fantastic: PURPLE", f2.toString());
        assertEquals("Fantastic: 8", f3.toString());
        assertEquals("Fantastic: GREEN", f4.toString());
    }

    @Test
    public void equalsTest() {
        assertTrue(f1.equals(f2));
        assertTrue(f1.equals(f3));
        assertTrue(f2.equals(f4));
        assertTrue(f1.equals(new Fantastic()));
    }
}

