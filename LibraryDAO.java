import java.sql.*;

public class LibraryDAO {

    // 1. Insert Book
    public void addBook(Book b) {

        String query = "INSERT INTO books VALUES(?,?,?,?)";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            ps.executeUpdate();

            System.out.println("Book added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display All Books
    public void displayBooks() {

        String query = "SELECT * FROM books";

        try (Connection con = new DBConnection().getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {

                System.out.println(
                    rs.getInt("bookId") + " | " +
                    rs.getString("bookName") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("availableCopies")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Register Member
    public void registerMember(LibraryMember m, String memberType) {

        String query = "INSERT INTO members VALUES(?,?,?)";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, m.getMemberId());
            ps.setString(2, m.getMemberName());
            ps.setString(3, memberType);

            ps.executeUpdate();

            System.out.println("Member registered successfully!");
            System.out.println("Borrow limit: " + m.calculateBorrowLimit());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Search Book using ID
    public void searchBook(int id) {

        String query = "SELECT * FROM books WHERE bookId=?";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

            } else {
                System.out.println("Book not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. Issue Book
    public void issueBook(int id) {

        String query = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId=? AND availableCopies > 0";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. Return Book
    public void returnBook(int id) {

        String query = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId=?";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 7. Display Available Books
    public void displayAvailableBooks() {

        String query = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = new DBConnection().getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    rs.getInt("bookId") + " | " +
                    rs.getString("bookName") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("availableCopies")
                );
            }

            if (!found) {
                System.out.println("No books are currently available!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}