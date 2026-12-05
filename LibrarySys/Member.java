package LibrarySys;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String Memberid;
    private String Name;
    private int maxAllowed;

    private List<LibraryItem> borrowedItems;

    public Member(String memberid, String name, int maxAllowed) {
        setMemberid (memberid) ;

        setName(name);
        setMaxAllowed(maxAllowed);
        borrowedItems = new ArrayList<>();



    }

    public String getMemberid() {
        return Memberid;
    }

    public void setMemberid(String memberid) {
        Memberid = memberid;
        if (memberid == null || memberid.trim().isEmpty()) {
            throw new IllegalArgumentException("memberid cannot be null or empty");
        }

    }


    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed) {

        if(maxAllowed <= 0) {
            throw new IllegalArgumentException("maxAllowed Must be positive");
        }
        this.maxAllowed = maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public void setBorrowedItems(List<LibraryItem> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }
public int getBorrowedItemCount() {
        return borrowedItems.size();
    }
    public boolean canBorrowMore() {
        return borrowedItems.size()<maxAllowed;

    }

    // Helper Method ****

    public void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }
    public void removeBorrowedItem(LibraryItem item) {
        borrowedItems.remove(item);
    }

}

