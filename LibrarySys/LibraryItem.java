package LibrarySys;

public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed;

    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;

    public LibraryItem(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
        this.id = "Item-" + nextNumber;
        this.borrowed = false;
        nextNumber++;
        totalItemsCreated++;


    }

    public String getID() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

    }

    public void markBorrowed() {
        this.borrowed = true;
    }

    public void markReturned() {
        this.borrowed = false;
    }

    public static int getTotalItemsCreated() {
        return LibraryItem.totalItemsCreated;
    }

    public void displayInfo() {
        System.out.println(
                getID() + " | " + getTitle() + " | " + getType()
                        + " |  loan"  + getLoanPeriodDays() + " days"
                        + " |" + (isBorrowed() ? " OUt" : " available")
        );

    }

    public abstract String getType();
    public abstract int getLoanPeriodDays();
}





