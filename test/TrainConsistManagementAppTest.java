import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class TrainConsistManagementAppTest {

    @Test
    void testFilterBogies() {

        List<Bogie> bogies = Arrays.asList(
                new Bogie("Sleeper", 50),
                new Bogie("AC Chair", 70),
                new Bogie("First Class", 65)
        );

        List<Bogie> result = TrainConsistManagementApp.filterBogies(bogies);

        // Check size
        assertEquals(2, result.size());

        // Check condition
        assertTrue(result.stream().allMatch(b -> b.capacity > 60));
    }
}