import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EventOrganizerTest {

    @Test
    void getName() {
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        assertEquals("Lois",e1.getName());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        assertEquals("Deron",e2.getName());
    }
    @Test
    void setName() {
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        e1.setName("Lois");
        assertEquals("Lois",e1.getName());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        e2.setName("Deron");
        assertEquals("Deron",e2.getName());
    }

    @Test
    void getContactNumber() {
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        assertEquals("0245679865",e1.getContactNumber());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        assertEquals("0254696320",e2.getContactNumber());
    }


    @Test
    void getCompanyName(){
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        assertEquals("Lois' Events",e1.getCompanyName());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        assertEquals("Deron's Events", e2.getCompanyName());

    }

    @Test
    void setCompanyName(){
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        e1.setCompanyName("Lois' Events");
        assertEquals("Lois' Events",e1.getCompanyName());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        e2.setCompanyName("Deron's Events");
        assertEquals("Deron's Events",e2.getCompanyName());
    }

    @Test
    void getCompanyEmail(){
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        assertEquals("loisevents@gmail.com", e1.getCompanyEmail());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        assertEquals("deronevents@gmail.com",e2.getCompanyEmail());
    }

    @Test
    void setCompanyEmail(){
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        e1.setCompanyEmail("loisevents@gmail.com");
        assertEquals("loisevents@gmail.com", e1.getCompanyEmail());
        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        e2.setCompanyEmail("deronevents@gmail.com");
        assertEquals("deronevents@gmail.com",e2.getCompanyEmail());
    }
    @Test
    void testToString() {
        EventOrganizer e1 = new EventOrganizer("Lois","0245679865","Lois' Events","loisevents@gmail.com");
        String expectedoutput = e1.toString();

        assertTrue(expectedoutput.contains("Lois"));
        assertTrue(expectedoutput.contains("0245679865"));
        assertTrue(expectedoutput.contains("Lois' Events"));
        assertTrue(expectedoutput.contains("loisevents@gmail.com"));

        EventOrganizer e2 = new EventOrganizer("Deron","0254696320","Deron's Events","deronevents@gmail.com");
        String output = e2.toString();

        assertTrue(output.contains("Deron"));
        assertTrue(output.contains("0254696320"));
        assertTrue(output.contains("Deron's Events"));
        assertTrue(output.contains("deronevents@gmail.com"));


    }
}