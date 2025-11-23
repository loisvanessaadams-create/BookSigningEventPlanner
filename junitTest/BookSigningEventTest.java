import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookSigningEventTest {

    @Test
    void testEventImplementsEventSchedule() {
        BookSigningEvent event = new BookSigningEvent();
        assertTrue(event instanceof EventSchedule,
                "BookSigningEvent should implement EventSchedule");
    }
}
