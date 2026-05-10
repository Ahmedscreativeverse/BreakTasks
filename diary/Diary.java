package diary;

import java.util.ArrayList;
import java.util.List;

public class Diary {


    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;


    private int entryIdCounter = 1;


    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }


    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            this.isLocked = false;
        } else {
            throw new IllegalArgumentException("Incorrect password! Cannot unlock diary.");
        }
    }


    public void lockDiary() {
        this.isLocked = true;
    }


    public boolean isLocked() {
        return isLocked;
    }


    public void createEntry(String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked! Unlock it before adding entries.");
        }
        Entry newEntry = new Entry(entryIdCounter, title, body);
        entries.add(newEntry);
        entryIdCounter++;
    }


    public void deleteEntry(int id) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked! Unlock it before deleting entries.");
        }
        Entry toDelete = findEntryById(id);
        entries.remove(toDelete);
    }


    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        throw new IllegalArgumentException("No entry found with ID: " + id);
    }


    public void updateEntry(int id, String newTitle, String newBody) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked! Unlock it before updating entries.");
        }
        Entry entry = findEntryById(id);
        entry.setTitle(newTitle);
        entry.setBody(newBody);
    }


    public String getUsername() {
        return username;
    }

    public List<Entry> getEntries() {
        return entries;
    }

    @Override
    public String toString() {
        return "Diary{username='" + username + "', isLocked=" + isLocked + ", entries=" + entries.size() + "}";
    }
}