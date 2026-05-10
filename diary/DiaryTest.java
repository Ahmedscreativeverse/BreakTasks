package diary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {


    private Diary diary;


    @BeforeEach
    public void setUp() {
        diary = new Diary("alice", "password123");
    }


    @Test
    public void testDiaryStartsLocked() {

        assertTrue(diary.isLocked());
    }

    @Test
    public void testUnlockDiaryWithCorrectPassword() {
        diary.unlockDiary("password123");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testUnlockDiaryWithWrongPasswordThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            diary.unlockDiary("wrongPassword");
        });
    }

    @Test
    public void testLockDiary() {
        diary.unlockDiary("password123");
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }


    @Test
    public void testCreateEntryWhenUnlocked() {
        diary.unlockDiary("password123");
        diary.createEntry("Day 1", "Had a great day!");
        assertEquals(1, diary.getEntries().size());
    }

    @Test
    public void testCreateEntryWhenLockedThrowsException() {

        assertThrows(IllegalStateException.class, () -> {
            diary.createEntry("Day 1", "Had a great day!");
        });
    }

    @Test
    public void testCreateMultipleEntries() {
        diary.unlockDiary("password123");
        diary.createEntry("Title 1", "Body 1");
        diary.createEntry("Title 2", "Body 2");
        diary.createEntry("Title 3", "Body 3");
        assertEquals(3, diary.getEntries().size());
    }


    @Test
    public void testFindEntryById() {
        diary.unlockDiary("password123");
        diary.createEntry("My Entry", "Some content");

        Entry found = diary.findEntryById(1);
        assertEquals("My Entry", found.getTitle());
        assertEquals("Some content", found.getBody());
    }

    @Test
    public void testFindEntryByIdThatDoesNotExistThrowsException() {
        diary.unlockDiary("password123");
        assertThrows(IllegalArgumentException.class, () -> {
            diary.findEntryById(999);
        });
    }


    @Test
    public void testDeleteEntry() {
        diary.unlockDiary("password123");
        diary.createEntry("Entry to Delete", "Will be gone soon");
        diary.deleteEntry(1);
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    public void testDeleteEntryWhenLockedThrowsException() {
        diary.unlockDiary("password123");
        diary.createEntry("Entry", "Body");
        diary.lockDiary(); // lock after creating

        assertThrows(IllegalStateException.class, () -> {
            diary.deleteEntry(1);
        });
    }

    @Test
    public void testDeleteNonExistentEntryThrowsException() {
        diary.unlockDiary("password123");
        assertThrows(IllegalArgumentException.class, () -> {
            diary.deleteEntry(999);
        });
    }


    @Test
    public void testUpdateEntry() {
        diary.unlockDiary("password123");
        diary.createEntry("Old Title", "Old Body");
        diary.updateEntry(1, "New Title", "New Body");

        Entry updated = diary.findEntryById(1);
        assertEquals("New Title", updated.getTitle());
        assertEquals("New Body", updated.getBody());
    }

    @Test
    public void testUpdateEntryWhenLockedThrowsException() {
        diary.unlockDiary("password123");
        diary.createEntry("Title", "Body");
        diary.lockDiary();

        assertThrows(IllegalStateException.class, () -> {
            diary.updateEntry(1, "New Title", "New Body");
        });
    }


    @Test
    public void testGetUsername() {
        assertEquals("alice", diary.getUsername());
    }

    @Test
    public void testNewDiaryHasNoEntries() {
        assertEquals(0, diary.getEntries().size());
    }

}