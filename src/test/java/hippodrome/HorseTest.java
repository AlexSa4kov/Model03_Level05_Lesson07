package hippodrome;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class HorseTest {

    @Mock
    MockedStatic<Horse> mockedHorse;


    @Test
    @DisplayName("Constructor. null -> IllegalArgumentException")
    public void constructor_WhenNameIsNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Horse(null, 1.0, 1.0));
    }

    @Test
    @DisplayName("Constructor. null -> message -> Name cannot be null")
    public void constructor_WhenNameIsNullThrowsMessage() {
        IllegalArgumentException exception = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new Horse(null, 1.0, 1.0)
        );
        assertEquals("Name cannot be null.", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   ", "\t", "\n", "\r", " \t\n "})
    @DisplayName("Constructor. BLANK -> IllegalArgumentException")
    public void constructor_WhenNameIsBlankThrows(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Horse(name, 1.0, 1.0));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   ", "\t", "\n", "\r", " \t\n "})
    @DisplayName("Constructor. BLANK -> message -> Name cannot be blank.")
    public void constructor_WhenNameIsBlankThrowsMessage(String name) {
        IllegalArgumentException exception = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new Horse(name, 1.0, 1.0)
        );
        assertEquals("Name cannot be blank.", exception.getMessage());
    }

    @Test
    @DisplayName("Constructor. Second Param -1 -> IllegalArgumentException")
    public void constructor_WhenSecondParamIsNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Horse("null", -1, 1.0));
    }

    @Test
    @DisplayName("Constructor. -1 -> message -> Speed cannot be negative.")
    public void constructor_WhenSecondParamIsNegativeThrowsMessage() {
        IllegalArgumentException exception = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new Horse("null", -1, 1.0)
        );
        assertEquals("Speed cannot be negative.", exception.getMessage());
    }

    @Test
    @DisplayName("Constructor. Third Param null -> IllegalArgumentException")
    public void constructor_WhenThirdIsNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Horse("null", 1.0, -1.0));
    }

    @Test
    @DisplayName("Constructor. null -> message -> Distance cannot be negative.")
    public void constructor_WhenThirdIsNegativeThrowsMessage() {
        IllegalArgumentException exception = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new Horse("null", 1.0, -1.0)
        );
        assertEquals("Distance cannot be negative.", exception.getMessage());
    }

    @Test
    @DisplayName("Check getName void")
    void getName() {
        String name = "RandomName";
        Horse horse = new Horse(name, 1.0, 1.0);
        assertEquals("RandomName", horse.getName());
    }

    @Test
    @DisplayName("Check getSpeed void")
    void getSpeed() {
        Double speed = 1.0;
        Horse horse = new Horse("RandomName", 1.0, speed);
        assertEquals(speed, horse.getSpeed());
    }

    @Test
    @DisplayName("Check getDistance void")
    void getDistance() {
        Double distance = 1.0;
        Horse horse = new Horse("RandomName", 1.0, distance);
        assertEquals(distance, horse.getDistance());
    }

    @Test
    @DisplayName("Check getDistance -> return 0")
    void getDistance_IfCreateWithTwoParams() {
        Double distance = 0.0;
        Horse horse = new Horse("RandomName", 1.0);
        assertEquals(distance, horse.getDistance());
    }

    @Test
    @DisplayName("Check move with getRandomNumber(0.2, 0.9)")
    void move() {
        Horse horse = new Horse("RandomName", 1.0, 1.0);
        horse.move();
        mockedHorse.verify(() -> Horse.getRandomDouble(0.2, 0.9));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.1, 0.5, 0.9})
    @DisplayName("Check move formula")
    void move_AssignsCalculatedDistance(double randomValue) {
        double initialDistance = 1.0;
        double speed = 1.0;
        double expectedDistance = initialDistance + speed * randomValue;
        mockedHorse.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(randomValue);
        Horse horse = new Horse("RandomName", speed, initialDistance);
        horse.move();
        assertEquals(expectedDistance, horse.getDistance(), 0.0001);
    }
}