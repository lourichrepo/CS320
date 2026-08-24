package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    // Tests that a valid contact is created correctly
    @Test
    void testContactCreation() {
        Contact contact = new Contact(
                "12345",
                "Louis",
                "Richards",
                "5017659299",
                "1216 Military Rd");

        assertEquals("12345", contact.getContactId());
        assertEquals("Louis", contact.getFirstName());
        assertEquals("Richards", contact.getLastName());
        assertEquals("5017659299", contact.getPhone());
        assertEquals("1216 Military Rd", contact.getAddress());
    }

    // Tests invalid contact ID values
    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345678901",
                    "Louis",
                    "Richards",
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    @Test
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    null,
                    "Louis",
                    "Richards",
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    // Tests invalid first name values
    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "LouisLouisL",
                    "Richards",
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    null,
                    "Richards",
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    // Tests invalid last name values
    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "RichardsLong",
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    null,
                    "5017659299",
                    "1216 Military Rd");
        });
    }

    // Tests invalid phone number values
    @Test
    void testPhoneNotTenDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "Richards",
                    "501765929",
                    "1216 Military Rd");
        });
    }

    @Test
    void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "Richards",
                    "501765929A",
                    "1216 Military Rd");
        });
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "Richards",
                    null,
                    "1216 Military Rd");
        });
    }

    // Tests invalid address values
    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "Richards",
                    "5017659299",
                    "1234567890123456789012345678901");
        });
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(
                    "12345",
                    "Louis",
                    "Richards",
                    "5017659299",
                    null);
        });
    }
}