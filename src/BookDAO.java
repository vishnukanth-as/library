import java.sql.*;

public class BookDAO {

    private Connection connect() throws Exception {
       Class.forName("com.mysql.cj.jdbc.Driver");


        String url = "jdbc:mysql://localhost:3306/bookdb?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";
        String pass = "skct12345";  // <-- Your MySQL password here

        return DriverManager.getConnection(url, user, pass);
    }

    public void addBook(String title, String author, double price) {
        try (Connection con = connect()) {
            String sql = "INSERT INTO books(title, author, price) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setDouble(3, price);
            ps.executeUpdate();
            System.out.println("Book Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        try (Connection con = connect()) {
            String sql = "SELECT * FROM books";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("author") + " | " +
                    rs.getDouble("price")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {
        try (Connection con = connect()) {
            String sql = "DELETE FROM books WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book Deleted!");
            else
                System.out.println("Book ID Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
