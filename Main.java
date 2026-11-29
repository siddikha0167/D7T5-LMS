import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryDAO dao = new LibraryDAO();

        int ch;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Register Student Member");
            System.out.println("4. Register Faculty Member");
            System.out.println("5. Search Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Available Books");
            System.out.println("9. Exit");

            System.out.println("Enter your choice:");
            ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.println("Enter Book ID:");
                    int id = sc.nextInt();

                    System.out.println("Enter Book Name:");
                    String name = sc.next();

                    System.out.println("Enter Author:");
                    String author = sc.next();

                    System.out.println("Enter Available Copies:");
                    int copies = sc.nextInt();

                    Book b = new Book(id, name, author, copies);

                    dao.addBook(b);

                    break;

                case 2:

                    dao.displayBooks();

                    break;

                case 3:

                    System.out.println("Enter Member ID:");
                    int sid = sc.nextInt();

                    System.out.println("Enter Student Name:");
                    String sname = sc.next();

                    LibraryMember student = new StudentMember(sid, sname);

                    dao.registerMember(student, "Student");

                    break;

                case 4:

                    System.out.println("Enter Member ID:");
                    int fid = sc.nextInt();

                    System.out.println("Enter Faculty Name:");
                    String fname = sc.next();

                    LibraryMember faculty = new FacultyMember(fid, fname);

                    dao.registerMember(faculty, "Faculty");

                    break;

                case 5:

                    System.out.println("Enter Book ID:");
                    int searchId = sc.nextInt();

                    dao.searchBook(searchId);

                    break;

                case 6:

                    System.out.println("Enter Book ID to issue:");
                    int issueId = sc.nextInt();

                    dao.issueBook(issueId);

                    break;

                case 7:

                    System.out.println("Enter Book ID to return:");
                    int returnId = sc.nextInt();

                    dao.returnBook(returnId);

                    break;

                case 8:

                    dao.displayAvailableBooks();

                    break;

                case 9:

                    System.out.println("Thank you for using Library Management System!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (ch != 9);

        sc.close();
    }
}