package contact;

import java.util.ArrayList;

public class ContactService {

    // Stores all contacts in memory
    private final ArrayList<Contact> contacts = new ArrayList<>();

    // Adds a contact if the ID is unique
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (findContact(contact.getContactId()) != null) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.add(contact);
    }

    // Deletes a contact using the contact ID
    public void deleteContact(String contactId) {
        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contact);
    }

    // Updates a contact's first name
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getExistingContact(contactId);
        contact.setFirstName(firstName);
    }

    // Updates a contact's last name
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getExistingContact(contactId);
        contact.setLastName(lastName);
    }

    // Updates a contact's phone number
    public void updatePhone(String contactId, String phone) {
        Contact contact = getExistingContact(contactId);
        contact.setPhone(phone);
    }

    // Updates a contact's address
    public void updateAddress(String contactId, String address) {
        Contact contact = getExistingContact(contactId);
        contact.setAddress(address);
    }

    // Returns a contact if the ID is found
    public Contact getContact(String contactId) {
        return findContact(contactId);
    }

    // Finds a contact by its unique ID
    private Contact findContact(String contactId) {
        for (Contact contact : contacts) {
            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }

        return null;
    }

    // Makes sure the contact exists before an update
    private Contact getExistingContact(String contactId) {
        Contact contact = findContact(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        return contact;
    }
}