import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class TrainConsistManagementAppTest {

    @Test
    void testGroupBogies() {

        List<Bogie> bogies = Arrays.asList(
                new Bogie("AC", 50),
                new Bogie("Sleeper", 70),
                new Bogie("AC", 65)
        );

        Map<String, List<Bogie>> result =
                TrainConsistManagementApp.groupBogies(bogies);

        // Expected vs Actual
        assertEquals(2, result.get("AC").size());
        assertEquals(1, result.get("Sleeper").size());
    }
}