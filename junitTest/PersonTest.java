import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.time.*;

class PersonTest {

    @Test
    void getName() {
        Person person = new Person("Matilda Adams","Ghanaian",LocalDate.of(2006,10,8));
        assertEquals("Matilda Adams",person.getName());
        Person person2 = new Person("Lois Adams","Ghanaian",LocalDate.of(2006,9,8));
        assertEquals("Lois Adams",person2.getName());
    }

    @Test
    void getNationality() {
        Person person = new Person("Matilda Adams","Ghanaian",LocalDate.of(2006,10,8));
        assertEquals("Ghanaian",person.getNationality());
        Person person2 = new Person("Lois Adams","Ghanaian",LocalDate.of(2006,9,8));
        assertEquals("Ghanaian",person2.getNationality());

    }

    @Test
    void getDateOfBirth() {
        Person person = new Person("Matilda Adams","Ghanaian",LocalDate.of(2006,10,8));
        assertEquals(LocalDate.of(2006,10,8),person.getDateOfBirth());
        Person person2 = new Person("Lois Adams","Ghanaian",LocalDate.of(2006,9,8));
        assertEquals(LocalDate.of(2006,9,8),person2.getDateOfBirth());
    }

    @Test
    void testToString() {
        Person person = new Person("Matilda Adams","Ghanaian",LocalDate.of(2006,10,8));
        String output = person.toString();
        assertTrue(output.contains("Matilda Adams"));
        assertTrue(output.contains("Ghanaian"));
        assertTrue(output.contains("2006-10-08"));

        Person person2 = new Person("Lois Adams","Ghanaian",LocalDate.of(2006,9,8));
        String output2 = person2.toString();
        assertTrue(output2.contains("Lois Adams"));
        assertTrue(output2.contains("Ghanaian"));
        assertTrue(output2.contains("2006-09-08"));

    }
}