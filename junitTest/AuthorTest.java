import org.junit.jupiter.api.Test;

import java.time.*;

import static org.junit.jupiter.api.Assertions.*;


class AuthorTest {


    @Test
    void getName() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3",LocalDate.of(1990,7,11));
        assertEquals("Lauren Roberts", author1.getName());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        assertEquals("Liz Tomforde", author2.getName());

    }
    @Test
    void setName() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3", LocalDate.of(1990, 7, 11));
        author1.setName("Lauren Roberts");
        assertEquals("Lauren Roberts", author1.getName());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999, 10, 31));
        author2.setName("Liz Tomforde");
        assertEquals("Liz Tomforde", author2.getName());
    }

    @Test
    void getBiography() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3",LocalDate.of(1990,7,11));
        assertEquals("YA author", author1.getBiography());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        assertEquals("Sports author", author2.getBiography());
    }

    @Test
    void setBiography(){
        Author author1 = new Author("Lauren Roberts", "YA author","American","3",LocalDate.of(1990,7,11));
        author1.setBiography("YA author");
        assertEquals("YA author", author1.getBiography());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7",LocalDate.of(1999,10,31));
        author2.setBiography("Sports author");
        assertEquals("Sports author",author2.getBiography());

    }

    @Test
    void getNationality() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3",LocalDate.of(1990,7,11));
        assertEquals("American", author1.getNationality());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        assertEquals("American", author2.getNationality());
    }

    @Test
    void setNationality() {
        Author author = new Author("Lauren Roberts", "YA author", "American", "3", LocalDate.of(1990, 7, 11));
        author.setNationality("American");
        assertEquals("American", author.getNationality());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999, 10, 31));
        author2.setNationality("American");
        assertEquals("American", author2.getNationality());
    }
    @Test
    void getNumberOfBooksPublished() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3",LocalDate.of(1990,7,11));
        assertEquals("3", author1.getNumberOfBooksPublished());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        assertEquals("7", author2.getNumberOfBooksPublished());

    }

    @Test
    void setNumberOfBooksPublished(){
        Author author = new Author("Lauren Roberts", "YA author","American","3",LocalDate.of(1990,7,11));
        author.setNumberOfBooksPublished("3");
        assertEquals("3",author.getNumberOfBooksPublished());
        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        author2.setNumberOfBooksPublished("7");
        assertEquals("7",author2.getNumberOfBooksPublished());
    }
    @Test
    public void testAuthorDateOfBirth(){
        Author author = new Author("Emily Henry","She is a contemporary romance author","American","9",LocalDate.of(2002,1,9));
        assertEquals(author.getDateOfBirth(),LocalDate.of(2002,1,9));
    }

    @Test
    void testToString() {
        Author author1 = new Author("Lauren Roberts", "YA author", "American", "3",LocalDate.of(1990,7,11));;
        String expectedOutput = author1.toString();
        assertTrue(expectedOutput.contains("Lauren Roberts"));
        assertTrue(expectedOutput.contains("YA author"));
        assertTrue(expectedOutput.contains("American"));
        assertTrue(expectedOutput.contains("3"));

        Author author2 = new Author("Liz Tomforde", "Sports author", "American", "7", LocalDate.of(1999,10,31));
        String output = author2.toString();
        assertTrue(output.contains("Liz Tomforde"));
        assertTrue(output.contains("Sports author"));
        assertTrue(output.contains("American"));
        assertTrue(output.contains("7"));
    }


    @Test
    public void testAuthorIsAPerson() {
        Author author = new Author();
        assertTrue(author instanceof Person);
    }

}