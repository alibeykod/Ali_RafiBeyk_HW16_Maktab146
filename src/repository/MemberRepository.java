package repository;

import exceptions.MemberExceptions;
import model.Member;
import util.DatabaseConnection;

import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberRepository {
    private DatabaseConnection databaseConnection = new DatabaseConnection();

    public int createNewMember(Member member) {
        String insertQuery = "INSERT INTO member(fullname , phone ) VALUES (? , ?)";

        try {
            byte var12;
            try (Connection connection = this.databaseConnection.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {
                    ps.setString(1, member.getFullName());
                    ps.setString(2, member.getPhone());
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        System.out.println("New Member [" + member.getFullName() + "] Created Successfully");
                        var12 = 1;
                        return var12;
                    }

                    System.out.println("Member [" + member.getFullName() + "] Not Created");
                    var12 = 0;
                }
            }

            return var12;
        } catch (SQLException var11) {
            throw new MemberExceptions("Member Has Not Create Exception Or Query is Wrong !");
        }
    }

    public void FindAMemberByID(int id) {
        String insertQuery = "SELECT FROM member WHERE id = ?";

        try {
            try (
                    Connection connection = this.databaseConnection.getConnection();
                    PreparedStatement ps = connection.prepareStatement(insertQuery);
            ) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    System.out.println("Member Has Been Found In [" + id + "] Index : ");
                    PrintStream var10000 = System.out;
                    String var10001 = rs.getString("fullname");
                    var10000.println("FullName [: " + var10001 + "] | Phone : [" + rs.getString("phone") + "]");
                } else {
                    System.out.println("Member With This [" + id + "] Not Found");
                }
            }

        } catch (SQLException var11) {
            throw new MemberExceptions("Member Not Found Exception Or Query is Wrong !");
        }
    }

    public int deleteMemberByID(int id) {
        String insertQuery = "DELETE FROM member WHERE id = ?";

        try {
            byte var12;
            try (Connection connection = this.databaseConnection.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {
                    ps.setInt(1, id);
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        System.out.println("Member With ID [" + id + "] Deleted Successfully ");
                        var12 = 1;
                        return var12;
                    }

                    System.out.println("Member With ID [" + id + "] Not Found ");
                    var12 = 0;
                }
            }

            return var12;
        } catch (SQLException var11) {
            throw new MemberExceptions("Member Has Not Delete Exception Or Query is Wrong!");
        }
    }
}
