package CardsTest;

import Cards.NormalAndCurses.RegularCard;
import Cards.Wishcards.Fantastic;
import Enums.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class EqualsTest {

    @Test
    public void basicCardEqualsTest() {
        assertEquals(new RegularCard(1, Color.BLUE), new RegularCard(1,Color.BLUE));
        assertEquals(new RegularCard(4, Color.RED), new RegularCard(4,Color.RED));
        assertNotEquals(new RegularCard(2, Color.BLUE), new RegularCard(1,Color.BLUE));
        assertNotEquals(new RegularCard(1, Color.RED), new RegularCard(1,Color.BLUE));
    }

    @Test
    public void fantasticEqualsTest() {
        assertEquals(new Fantastic(), new Fantastic());
        assertNotEquals(new Fantastic(), new RegularCard(1, Color.BLUE));
    }

}

