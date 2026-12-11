import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Libaray libaray = new Libaray();

        String choice;

        do {

            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Item");
            System.out.println("2. Register Member");
            System.out.println("3. Display Items");
            System.out.println("4. Display Members");
            System.out.println("5. Borrow Item");
            System.out.println("6. Return Item");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextLine();
            switch (choice) {
                case "1":
                    additem(input, libaray);
                    break;
                case"2" :
                    registerMember(input,libaray);
                    break;
                case"3" :
                    displayItems(libaray);
                    break;
                case"4" :
                    displayMemers(libaray);
                    break;
                case"5" :
                    borrowItem(input,libaray);
                    break;
                case "6" :
                    returnItem(input,libaray);
                    break;
                case "0":
                    System.out.println("goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");

            }

        } while (!choice.equals("0"));

        System.out.println("Goodbye!");


    }

    public static void additem(Scanner input, Libaray libaray) {
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        System.out.print("Choose item type: ");
        int type = Integer.parseInt(input.nextLine());

        System.out.print("Enter catalogue ID: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Enter title: ");
        String title = input.nextLine();

        libararyitem item = null;

        if (type == 1) {

            System.out.print("Enter author: ");
            String author = input.nextLine();

            item = new Book(id, title, author);

        } else if (type == 2) {

            System.out.print("Enter issue number: ");
            int issue = Integer.parseInt(input.nextLine());
            item = new Magazine(id, title, issue);

        } else if (type == 3) {

            System.out.print("Enter duration: ");
            int durationMinutes = Integer.parseInt(input.nextLine());

            item = new DVD(id, title, durationMinutes);

        } else {
            System.out.println("Invalid item type!");
            return;
        }

        if (libaray.additem(item)) {
            System.out.println("Item added successfully!");
        } else {
            System.out.println("Failed to add item!");
        }
    }
    public static void registerMember(Scanner input, Libaray library) {

        System.out.println("1. Student");
        System.out.println("2. Teacher");
        System.out.print("Choose member type: ");

        int type = Integer.parseInt(input.nextLine());

        System.out.print("Enter membership ID: ");
        int id = Integer.parseInt(input.nextLine());

        System.out.print("Enter name: ");
        String name = input.nextLine();

        Member member = null;

        if (type == 1) {

            System.out.print("Enter grade: ");
            int grade = Integer.parseInt(input.nextLine());

            member = new Student(id, name, grade);

        } else if (type == 2) {

            System.out.print("Enter department: ");
            String department = input.nextLine();
            member = new Teacher(id, name, department);

        } else {

            System.out.println("Invalid member type!");
            return;
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered successfully!");
        } else {
            System.out.println("Failed to register member!");
        }
    }
    public static void displayItems(Libaray library) {

        System.out.println("\n===== Library Items =====");

        library.displayItems();

    }

    public static void displayMemers(Libaray library) {

        System.out.println("\n===== Library Items =====");

        library.displayMembers();

    }
    public static void borrowItem(Scanner input, Libaray library) {

        System.out.print("Enter catalogue ID: ");
        int itemId = Integer.parseInt(input.nextLine());

        System.out.print("Enter membership ID: ");
        int memberId = Integer.parseInt(input.nextLine());

        if (library.borrowItem(itemId, memberId)) {
            System.out.println("Item borrowed successfully!");
        } else {
            System.out.println("Failed to borrow item!");
        }
    }
    public static void returnItem(Scanner input, Libaray library) {

        System.out.print("Enter catalogue ID: ");
        int itemId = Integer.parseInt(input.nextLine());

        System.out.print("Enter membership ID: ");
        int memberId = Integer.parseInt(input.nextLine());

        System.out.print("Enter days late: ");
        int daysLate = Integer.parseInt(input.nextLine());

        double fee = library.returnItem(itemId, memberId, daysLate);

        if (fee >= 0) {
            System.out.println("Item returned successfully!");
            System.out.println("Late fee: " + fee);
        } else {
            System.out.println("Failed to return item!");
        }
    }

        }
