package com.contactmanager;

import java.util.ArrayList;
import java.util.List;

public class ContactStore {
    private static List<Contact> contacts = new ArrayList<>();

    public static void add(Contact c) {
        contacts.add(c);
    }

    public static List<Contact> getAll() {
        return contacts;
    }

    public static Contact getByIndex(int index) {
        if (index >= 0 && index < contacts.size()) {
            return contacts.get(index);
        }
        return null;
    }

    public static void update(int index, Contact c) {
        contacts.set(index, c);
    }

    public static void delete(int index) {
        contacts.remove(index);
    }
}
