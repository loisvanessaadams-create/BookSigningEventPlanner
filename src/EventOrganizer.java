public class EventOrganizer {
    private String name;
    private String contactNumber;
    private String companyName;
    private String companyEmail;

    public EventOrganizer(){

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public EventOrganizer(String name, String contactNumber, String companyName, String companyEmail) {

        this.name = name;
        this.contactNumber = contactNumber;
        this.companyName = companyName;
        this.companyEmail = companyEmail;

    }
    public String getName() {
        return name;
    }
    public String getContactNumber() {
        return contactNumber;
    }
    public String getCompanyName() {
        return companyName;
    }
    public String getCompanyEmail() {
        return companyEmail;
    }

    public String toString() {
        return "name" + getName()+
                "\ncontactNumber" + getContactNumber()+
                "\ncompanyName" + getCompanyName()+
                "\ncompanyEmail" + getCompanyEmail();
    }
}
