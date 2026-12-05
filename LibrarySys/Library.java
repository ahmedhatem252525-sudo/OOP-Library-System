package LibrarySys;

import javax.xml.catalog.Catalog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {
    private Map<String, LibraryItem> Catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {
        Catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {
        Catalog.put(item.getID(),  item);

        System.out.println("Added LibraryItem " + item.getID());

    }
    public void addMember(Member member) {
        members.put(member.getMemberid(),  member);
    }
    public void borrowItem(String memberid, String itemid) throws LibraryException {

        Member member = members.get(memberid);
        if(member == null)
            throw new LibraryException("Member not found");

        LibraryItem item = Catalog.get(itemid);
        if(item == null)
            throw new LibraryException("Item not found");

        if(item.isBorrowed())
            throw new LibraryException("This item is already borrowed");
        if(!member.canBorrowMore()){
            throw new LibraryException("Member reached to borrow limits");

        }

        item.markBorrowed();

         member.addBorrowedItem(item);

        borrowedIds.add(itemid);

        System.out.println("Borrowed " + itemid + " to " + memberid);


    }

    public void returnItem(String memberid, String itemid) throws LibraryException {
        Member member = members.get(memberid);
        if(member == null)
            throw new LibraryException("Member not found");
        LibraryItem item = Catalog.get(itemid);
        if(item == null)
            throw new LibraryException("Item not found");
        if(!member.getBorrowedItems().contains(item))
            throw new LibraryException("Item not borrowed");

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemid);

        System.out.println("Returned " + itemid + " by " + memberid);

    }

    public void listCatalog (){
        if(Catalog.isEmpty()){
            System.out.println("Catalog is empty");
            return;
        }
        for(LibraryItem item : Catalog.values()){

            item.displayInfo();
        }

     }
     public void printReport(){
        Map<String, Integer> itemByType = new HashMap<>();
        for(LibraryItem item : Catalog.values()){
            String type = item.getType();

            itemByType.put(type,itemByType.getOrDefault(type,0)+1);


        }

         System.out.println("-------------Report-------------");

         System.out.println("Total items: " + Catalog.size());

         System.out.println("Currently out: " + borrowedIds.size());

         System.out.println(" borrowed ids : " + borrowedIds);

         System.out.println("Item by Type : " + itemByType);

         System.out.println("Total Created : " + LibraryItem.getTotalItemsCreated());




         }

         //   Bouns**************//

    public void searchItemByTitle(String title) {

        boolean found = false;

        for (LibraryItem item : Catalog.values()) {

            if (item.getTitle().equalsIgnoreCase(title)) {

                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Item not found.");
        }
    }


    public void listAvailableItems() {

        boolean found = false;

        for (LibraryItem item : Catalog.values()) {

            if (!item.isBorrowed()) {

                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available items.");
        }
    }



}
