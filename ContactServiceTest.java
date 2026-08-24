package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

    // Tests adding a contact
    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact(
                "1001",
                "Louis",
                "Richards",
                "5017659299",
                "1216 Military Rd");

        service.addContact(contact);

        assertEquals(contact, service.getContact("1001"));
    }

    // Tests that duplicate contact IDs are rejected
    @Test
    void testAddDuplicateContact() {
        ContactService service = new ContactService();

        Contact firstContact = new Contact(
                "1001",
                "Louis",
                "Richards",
                "5017659299",
                "1216 Military Rd");

        Contact secondContact = new Contact(
                "1001",
                "James",
                "Richards",
                "5017659300",
                "88 Oak Street");

        service.addContact(firstContact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(secondContact);
        });
    }

    // Tests deleting a contact
    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact(
                "1001",
                "Louis",
                "Richards",
                "5017659299",
                "1216 Military Rd");

        service.addContact(contact);
        service.deleteContact("1001");

        assertNull(service.getContact("1001"));
    }

    // Tests updating the first name
    @Test
    void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = createContact();

        service.addContact(contact);
        service.updateFirstName("1001", "James");

        assertEquals("James", service.getContact("1001").getFirstName());
    }

    // Tests updating the last name
    @Test
    void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = createContact();

        service.addContact(contact);
        service.updateLastName("1001", "Johnson");

        assertEquals("Johnson", service.getContact("1001").getLastName());
    }

    // Tests updating the phone number
    @Test
    void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = createContact();

        service.addContact(contact);
        service.updatePhone("1001", "5015550101");

        assertEquals("5015550101", service.getContact("1001").getPhone());
    }

    // Tests updating the address
    @Test
    void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = createContact();

        service.addContact(contact);
        service.updateAddress("1001", "77 Pine Street");

        assertEquals("77 Pine Street", service.getContact("1001").getAddress());
    }

    // Creates a basic contact used by the update tests
    private Contact createContact() {
        return new Contact(
                "1001",
                "Louis",
                "Richards",
                "5017659299",
                "1216 Military Rd");
    }
}