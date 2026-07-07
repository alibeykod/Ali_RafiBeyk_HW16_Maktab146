package repository;

import exceptions.BookExceptions;
import model.Book;
import util.DatabaseConnection;

import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookRepository {
    private DatabaseConnection databaseConnection = new DatabaseConnection();

    public int create(Book book) {
        String insertQuery = "INSERT INTO book(title , author , price , stock) VALUES (? , ? , ? , ?) ";
        try {
            byte var12;
            try (Connection connection = this.databaseConnection.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {
                    ps.setString(1, book.getTitle());
                    ps.setString(2, book.getAuthor());
                    ps.setDouble(3, book.getPrice());
                    ps.setInt(4, book.getStock());
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        System.out.println(book.getTitle() + " Has Been Added Successfully");
                        var12 = 1;
                        return var12;
                    }

                    System.out.println(book.getTitle() + " Has Been Not Added !!!");
                    var12 = 0;
                }
            }

            return var12;
        } catch (SQLException var11) {
            throw new BookExceptions("Book Has Not Add Exception Or Query is Wrong !");
        }
    }

    public void findBooKByID(int id) {
        String insertQuery = "SELECT * FROM book WHERE id = ?";

        try {
            try (
                    Connection connection = this.databaseConnection.getConnection();
                    PreparedStatement ps = connection.prepareStatement(insertQuery);
            ) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    PrintStream var10000 = System.out;
                    String var10001 = String.valueOf(rs);
                    var10000.println(var10001 + " Has Been Found At [" + id + "] Index : ");
                    var10000 = System.out;
                    int var13 = rs.getInt(id);
                    var10000.println("Id : " + var13 + " |Title [:" + rs.getString("title") + "] |Author : [" + rs.getString("author") + " ] | Price : [" + rs.getDouble("price") + "] | [Stock : [" + rs.getInt("stock") + "]");
                } else {
                    System.out.println("This Id : [" + id + "] Has Not Found");
                }
            }

        } catch (SQLException var11) {
            throw new BookExceptions("Book Not Found Exception Or Query is Wrong");
        }
    }

    public int UpdateBooksPrice(int id, double newPrice) {
        String insertQuery = "UPDATE book Set price = ? WHERE id = ?";

        try {
            byte var14;
            try (Connection connection = this.databaseConnection.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {
                    ps.setDouble(1 , newPrice);
                    ps.setInt(2,id);
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        System.out.println("The Price Of Book With Id [" + id + "] Has Been Updated");
                        var14 = 1;
                        return var14;
                    }

                    System.out.println("Book with Id [" + id + "] Not Founded !");
                    var14 = 0;
                }
            }

            return var14;
        } catch (SQLException var13) {
            throw new BookExceptions("Book Has Not Update Exception Or Query is Wrong!");
        }
    }

    public int DeleteABook(int id) {
        String insertQuery = "DELETE FROM book WHERE id = ?";

        try {
            byte var12;
            try (Connection connection = this.databaseConnection.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {
                    ps.setInt(1, id);
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        System.out.println("The Book With Id [" + id + "] Has Been Deleted ");
                        var12 = 1;
                        return var12;
                    }

                    System.out.println("The Book With Id [" + id + "] Not Founded");
                    var12 = 0;
                }
            }

            return var12;
        } catch (SQLException var11) {
            throw new BookExceptions("Book Has Not Delete Exception Or Query is Wrong !");
        }
    }

    public void showAllBooks() throws SQLException {
        Connection connection = this.databaseConnection.getConnection();
        String insertQuery = "SELECT * FROM book ";
        connection.prepareStatement(insertQuery);
    }

    public Book searchBookById(int id){

    }
}
