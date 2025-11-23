import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    void getTitle() {
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        assertEquals("Powerless",book1.getTitle());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        assertEquals("Rewind it Back",book2.getTitle());
    }

    @Test
    void setTitle(){
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        book1.setTitle("Powerless");
        assertEquals("Powerless",book1.getTitle());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        book2.setTitle("Rewind it Back");
        assertEquals("Rewind it Back",book2.getTitle());
    }

    @Test
    void getGenre() {
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        assertEquals("YA fantasy", book1.getGenre());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        assertEquals("Sports book",book2.getGenre());

    }
    @Test
    void setGenre(){
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        book1.setTitle("YA fantasy");
        assertEquals("YA fantasy",book1.getGenre());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        book2.setGenre("Sports book");
        assertEquals("Sports book",book2.getGenre());
    }


    @Test
    void getNoOfPages() {
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        assertEquals(450,book1.getNoOfPages());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        assertEquals(685,book2.getNoOfPages());
    }
    @Test
    void setNoOfPages(){
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        book1.setNoOfPages(685);
        assertEquals(685,book1.getNoOfPages());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        book2.setNoOfPages(685);
        assertEquals(685,book2.getNoOfPages());
    }


    @Test
    void getPrice() {
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        assertEquals(150,book1.getPrice());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        assertEquals(180,book2.getPrice());
    }
    @Test
    void setPrice(){
        Book book1 = new Book("Powerless","YA fantasy",450,150);
        book1.setPrice(150);
        assertEquals(150,book1.getPrice());
        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        book2.setPrice(180);
        assertEquals(180,book2.getPrice());
    }

    @Test
    void testToString() {
        Book book1 = new Book("Powerless","YA fantasy",450,150);

        String output = book1.toString();
        assertTrue(output.contains("Powerless"));
        assertTrue(output.contains("YA fantasy"));
        assertTrue(output.contains("450"));
        assertTrue(output.contains("150"));

        Book book2 = new Book("Rewind it Back","Sports book",685,180);
        String expectedoutput =book2.toString();
        assertTrue(expectedoutput.contains("Rewind it Back"));
        assertTrue(expectedoutput.contains("Sports book"));
        assertTrue(expectedoutput.contains("685"));
        assertTrue(expectedoutput.contains("180"));
    }
}