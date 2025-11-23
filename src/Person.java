import java.time.*;
public class Person {
    protected String name;
    protected String nationality;
    protected LocalDate dateOfBirth;

    public Person(){
    }
    public Person(String name, String nationality,LocalDate dateOfBirth) {
        this.name = name;
        this.nationality = nationality;
        this.dateOfBirth = dateOfBirth;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getName(){
        return name;
    }
    public String getNationality(){
        return nationality;
    }
    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    @Override
    public String toString(){
        return "Name: " + getName() + "\nNationality: " + getNationality() +"Date Of Birth: " + getDateOfBirth();
    }

}
