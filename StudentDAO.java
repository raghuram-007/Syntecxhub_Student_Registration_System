import java.sql.*;

public class StudentDAO {

    // CREATE
    public void addStudent(String name, String email, String course, int age) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students VALUES(NULL,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setInt(4, age);
            ps.executeUpdate();
            System.out.println("Student Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1)+" "+
                    rs.getString(2)+" "+
                    rs.getString(3)+" "+
                    rs.getString(4)+" "+
                    rs.getInt(5)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateStudent(int id, String course) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("UPDATE students SET course=? WHERE id=?");
            ps.setString(1, course);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Student Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("DELETE FROM students WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
