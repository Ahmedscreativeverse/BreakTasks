package diary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {


    private Diaries diaries;


    @BeforeEach
    public void setUp() {
        diaries = new Diaries();
    }



    @Test
    public void testAddDiary() {
        diaries.add("alice", "password123");
        assertEquals(1, diaries.getDiaries().size());
    }

    @Test
    public void testAddMultipleDiaries() {
        diaries.add("alice", "password123");
        diaries.add("bob", "securePass");
        diaries.add("charlie", "mySecret");
        assertEquals(3, diaries.getDiaries().size());
    }

    @Test
    public void testNewDiariesCollectionIsEmpty() {
        assertEquals(0, diaries.getDiaries().size());
    }



    @Test
    public void testFindByUsername() {
        diaries.add("alice", "password123");
        Diary found = diaries.findByUsername("alice");
        assertNotNull(found);
        assertEquals("alice", found.getUsername());
    }

    @Test
    public void testFindByUsernameNotFoundThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.findByUsername("nonexistent");
        });
    }

    @Test
    public void testFindCorrectDiaryAmongMultiple() {
        diaries.add("alice", "pass1");
        diaries.add("bob", "pass2");
        diaries.add("charlie", "pass3");

        Diary found = diaries.findByUsername("bob");
        assertEquals("bob", found.getUsername());
    }



    @Test
    public void testDeleteDiary() {
        diaries.add("alice", "password123");
        diaries.delete("alice", "password123");
        assertEquals(0, diaries.getDiaries().size());
    }

    @Test
    public void testDeleteDiaryWithWrongPasswordThrowsException() {
        diaries.add("alice", "password123");
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("alice", "wrongPassword");
        });
    }

    @Test
    public void testDeleteNonExistentDiaryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("ghost", "pass");
        });
    }

    @Test
    public void testDeleteOnlyRemovesTargetDiary() {
        diaries.add("alice", "pass1");
        diaries.add("bob", "pass2");
        diaries.delete("alice", "pass1");

        assertEquals(1, diaries.getDiaries().size());
        assertEquals("bob", diaries.getDiaries().get(0).getUsername());
    }


}