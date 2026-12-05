package hippodrome;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class HippodromeTest {

    @Test
    @DisplayName("Constructor -> Horse is null -> Exception")
    public void constructor_WhenHorsesIsNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
    }

    @Test
    @DisplayName("Constructor -> Horse is null -> Message")
    public void constructor_WhenHorsesIsNullThrowsMessage() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Hippodrome(null)
        );
        assertEquals("Horses cannot be null.", exception.getMessage());
    }

    @Test
    @DisplayName("Constructor -> List is empty -> Throws")
    public void constructor_WhenHorsesIsEmptyListThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(new ArrayList<>()));
    }

    @Test
    @DisplayName("Constructor -> List is empty -> Message")
    public void constructor_WhenHorsesIsEmptyListMessage() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Hippodrome(new ArrayList<>())
        );
        assertEquals("Horses cannot be empty.", exception.getMessage());
    }

    @Test
    @DisplayName("Return all horses")
    public void getHorses_ReturnListOfHorses() {
        List<Horse> horsesList = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            horsesList.add(new Horse("Horse " + i, i + 1.0, i + 2.0));
        }

        Hippodrome hippodrome = new Hippodrome(horsesList);
        assertEquals(horsesList, hippodrome.getHorses());
    }

    @Test
    @DisplayName("Move in Hippodrome")
    public void move_CallsMoveAllHorses() {
        List<Horse> horses = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            horses.add(Mockito.mock(Horse.class));
        }
        Hippodrome hippodrome = new Hippodrome(horses);
        hippodrome.move();

        for (Horse horse : horses) {
            Mockito.verify(horse).move();
        }
    }

    @Test
    @DisplayName("getWiner -> return MAX distance")
    public void getWinner_ReturnHorseWithMaxDistance() {
        Horse horse1 = new Horse("Horse 1", 10.0, 15.0);
        Horse horse2 = new Horse("Horse 2", 10.0, 42.5);
        Horse horse3 = new Horse("Horse 3", 10.0, 20.0);

        Hippodrome hippodrome = new Hippodrome(List.of(horse1, horse2, horse3));

        assertSame(horse2, hippodrome.getWinner());
    }
}