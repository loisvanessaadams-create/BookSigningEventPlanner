import java.time.*;
public interface EventSchedule {
    public LocalDate getDate();
    public LocalTime getStartTime();
    public LocalTime getEndTime();
}
