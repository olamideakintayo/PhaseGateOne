
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FireDrillThreeTest {

    @Test
    void testThatGetsElementsInTheEvenIndex() {
        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expected = {1, 3, 5, 7, 9};
        int[] result = FireDrillThree.TaskFour(input);
        assertArrayEquals(expected, result);
    }
        @Test
        void testTaskFiveReturnsOddIndexElements() {
            int[] input = {10, 20, 30, 40, 50, 60};
            int[] expected = {20, 40, 60};
            int[] result = FireDrillThree.TaskFive(input);
            assertArrayEquals(expected, result);
        }
    }
