import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student s) {
        try {
            Connection con = DBconnection.getConnection();

            String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getMarks());

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllStudents() {
        try {
            Connection con = DBconnection.getConnection();
            String query = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Student List ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("roll_no") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("course") + " | " +
                                rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStudentMarks(int rollNo, int newMarks) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "UPDATE students SET marks = ? WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, newMarks);
            ps.setInt(2, rollNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Marks Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int rollNo) {
        try {
            Connection con = DBconnection.getConnection();
            String query = "DELETE FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, rollNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
