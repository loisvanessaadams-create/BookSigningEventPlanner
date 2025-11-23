import java.time.LocalDate;

public class Author extends Person {
    private String biography;
    private String numberOfBooksPublished;

    public Author(){
        super();

    }
    public Author(String name, String biography, String nationality, String numberOfBooksPublished, LocalDate dateOfBirth){
        super(name ,nationality,dateOfBirth);
        this.biography = biography;
        this.numberOfBooksPublished = numberOfBooksPublished;

    }

    public String getBiography() {
        return biography;
    }

    public String getNumberOfBooksPublished() {
        return numberOfBooksPublished;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public void setNumberOfBooksPublished(String numberOfBooksPublished) {
        this.numberOfBooksPublished = numberOfBooksPublished;
    }

    @Override
    public String toString(){
        return super.toString() +
                "\nAuthor's biography: " + getBiography()+
                "\nNumber of books author has published: " + getNumberOfBooksPublished();
    }

}
