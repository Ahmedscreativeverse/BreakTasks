package diary;

import java.util.ArrayList;
import java.util.List;

public class Diaries {


    private List<Diary> diaries;

    public Diaries() {
        this.diaries = new ArrayList<>();
    }


    public void add(String username, String password) {
        Diary newDiary = new Diary(username, password);
        diaries.add(newDiary);
    }


    public Diary findByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }
        throw new IllegalArgumentException("No diary found for username: " + username);
    }


    public void delete(String username, String password) {
        Diary diary = findByUsername(username);

        diary.unlockDiary(password);
        diaries.remove(diary);
    }


    public List<Diary> getDiaries() {
        return diaries;
    }
}