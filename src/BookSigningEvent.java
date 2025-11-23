import java.time.*;
public class BookSigningEvent implements EventSchedule{
    private String eventName;
    private String location;
    private LocalDate date;
    private LocalTime startTime;
    private Duration duration;
    private String featuredBook;
    private String featuredAuthor;

    BookSigningEvent(){

    }
    BookSigningEvent(String eventName, String location, LocalDate date, LocalTime startTime, Duration duration, String featuredBook, String featuredAuthor) {
        this.eventName = eventName;
        this.location = location;
        this.date = date;
        this.startTime = startTime;
        this.duration = duration;
        this.featuredBook = featuredBook;
        this.featuredAuthor = featuredAuthor;
    }
    BookSigningEvent(String featuredBook, String featuredAuthor) {
        this.featuredBook = featuredBook;
        this.featuredAuthor = featuredAuthor;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    @Override
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    @Override
    public LocalTime getStartTime() {
        return startTime;
    }


    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }

    public String getFeaturedBook() {
        return featuredBook;
    }

    public void setFeaturedBook(String featuredBook) {
        this.featuredBook = featuredBook;
    }

    public String getFeaturedAuthor() {
        return featuredAuthor;
    }

    public void setFeaturedAuthor(String featuredAuthor) {
        this.featuredAuthor = featuredAuthor;
    }

    public String getFormattedDuration(){
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();

        if(hours > 0 && minutes >0){
            return hours + "hours" + minutes + "minutes";
        }else if(hours > 0) {
            return hours + " hours";
        }else{
            return minutes + " minutes";
        }
    }
    @Override

    public LocalTime getEndTime(){
        return startTime.plus(duration);
    }

    @Override
    public String toString() {
        return "eventName: " + getEventName() +
                "\n "+ "location: " + getLocation()+
                "\n " + "Date of Event: " + getDate() +
                "\n " + "Time the event starts: " + getStartTime() +
                "\n " + "The event takes: " +  getFormattedDuration() +
                "\n " + "The event ends at " + getEndTime() +
                "\n " + "The featured book is: " + getFeaturedBook() +
                "\n " + "The featured author is: " + getFeaturedAuthor();

    }
}
