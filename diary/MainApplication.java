package diary;

public class MainApplication {


    private Diaries diaries;


    public MainApplication() {
        this.diaries = new Diaries();
    }


    public static void main(String[] args) {
        MainApplication app = new MainApplication();


        app.diaries.add("alice", "password123");
        app.diaries.add("bob", "securePass");


        Diary aliceDiary = app.diaries.findByUsername("alice");
        aliceDiary.unlockDiary("password123");

        aliceDiary.createEntry("My First Day", "Today was a great day!");
        aliceDiary.createEntry("Weekend Plans", "Going to the beach.");

        System.out.println("Alice's entries:");
        for (Entry entry : aliceDiary.getEntries()) {
            System.out.println("  - " + entry);
        }


        aliceDiary.updateEntry(1, "My First Day (Updated)", "Today was an amazing day!");
        System.out.println("\nAfter update:");
        System.out.println("  - " + aliceDiary.findEntryById(1));


        aliceDiary.deleteEntry(2);
        System.out.println("\nAfter deleting entry 2, Alice has " + aliceDiary.getEntries().size() + " entry/entries.");


        aliceDiary.lockDiary();
        System.out.println("\nAlice's diary locked: " + aliceDiary.isLocked());


        app.diaries.delete("bob", "securePass");
        System.out.println("Total diaries remaining: " + app.diaries.getDiaries().size());
    }
}