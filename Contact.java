package contact;

public class Contact {

    // Contact information fields
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // Creates a contact and checks each requirement
    public Contact(String contactId, String firstName, String lastName,
            String phone, String address) {

        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }

        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // Returns the contact ID
    public String getContactId() {
        return contactId;
    }

    // Returns the first name
    public String getFirstName() {
        return firstName;
    }

    // Returns the last name
    public String getLastName() {
        return lastName;
    }

    // Returns the phone number
    public String getPhone() {
        return phone;
    }

    // Returns the address
    public String getAddress() {
        return address;
    }

    // Updates the first name after checking the value
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }

        this.firstName = firstName;
    }

    // Updates the last name after checking the value
    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }

        this.lastName = lastName;
    }

    // Updates the phone number after checking the value
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        this.phone = phone;
    }

    // Updates the address after checking the value
    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }

        this.address = address;
    }
}