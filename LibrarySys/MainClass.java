package LibrarySys;

import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

public class MainClass
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        Library lib = new Library();

        int Choice ;

        do {
            System.out.println("=========Library Leading System ===========");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Search Item by Title");
            System.out.println("8. Show available Items");
            System.out.println("9. Exit");

            Choice = readInt(input , "Enter Choice");
            switch(Choice)
                {
                case 1:
                    System.out.println("Choose item type:");
                    System.out.println("1. Book");
                    System.out.println("2. Magazine");
                    System.out.println("3. DVD");

                    int type = readInt(input, "Enter type: ");

                    try {

                        System.out.print("Enter title: ");
                        String title = input.nextLine();

                        if (type == 1) {

                            System.out.print("Enter author: ");
                            String author = input.nextLine();

                            int pages = readInt(input, "Enter pages: ");

                            lib.addItem(
                                   new Book(title, author, pages)
                            );

                        } else if (type == 2) {

                            int issue = readInt(input, "Enter issue number: ");

                            lib.addItem(
                                    new Magazine(title, issue)
                            );

                        } else if (type == 3) {

                            int runtime = readInt(
                                    input, "Enter runtime minutes: "
                            );

                            lib.addItem(
                                    new DVD(title, runtime)
                            );

                        } else {

                            System.out.println("Invalid item type.");
                            break;
                        }

                        System.out.println("Item added successfully.");

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                    case 2:

                        try {

                            System.out.print("Enter member ID: ");
                            String memberId = input.nextLine();

                            System.out.print("Enter member name: ");
                            String name = input.nextLine();

                            int maxAllowed = readInt(
                                    input, "Enter maximum allowed items: "
                            );

                            Member member = new Member(
                                    memberId, name, maxAllowed
                            );

                            lib.addMember(member);

                            System.out.println("Member added successfully.");

                        } catch (IllegalArgumentException e) {

                            System.out.println("Error: " + e.getMessage());
                        }

                        break;

                    case 3:

                        System.out.print("Member ID: ");
                        String borrowMemberId = input.nextLine();

                        System.out.print("Item ID: ");
                        String borrowItemId = input.nextLine();

                        try {

                            lib.borrowItem(
                                    borrowMemberId, borrowItemId
                            );

                        } catch (LibraryException e) {

                            System.out.println(
                                    "Could not borrow: " + e.getMessage()
                            );
                        }

                        break;

                    case 4:

                        System.out.print("Member ID: ");
                        String returnMemberId = input.nextLine();

                        System.out.print("Item ID: ");
                        String returnItemId = input.nextLine();

                        try {

                            lib.returnItem(
                                    returnMemberId, returnItemId
                            );

                        } catch (LibraryException e) {

                            System.out.println(
                                    "Could not return: " + e.getMessage()
                            );
                        }

                        break;

                    case 5:

                        lib.listCatalog();

                        break;

                    case 6:

                        lib.printReport();

                        break;
                    case 7:

                        System.out.println("Enter item title.");
                        String searchTitle = input.nextLine();
                        lib.searchItemByTitle(searchTitle);

                        break;
                    case 8:

                        lib.listAvailableItems();

                        break;

                    case 9:

                        System.out.println(
                                "Thank you for using Library Lending System."
                        );

                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

        } while (Choice != 9);

        input.close();
    }

    public static int readInt(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }


}

