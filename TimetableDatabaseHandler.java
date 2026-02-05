
import java.sql.*;
import java.util.*;

public class TimetableDatabaseHandler {
    public static final String DB_URL = "jdbc:mysql://localhost:3306/timetable_db";
    public static final String USER = "root";
    public static final String PASS = "Yash@#123";

    public Connection connection;

    public TimetableDatabaseHandler() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
            connection.setAutoCommit(false); // Disable auto-commit for transaction management
            System.out.println("Database Connected Successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Insert Teachers
    public void insertTeachers(List<Teacher> teachers) {
        try {
            String query = "INSERT INTO teachers (teacher_name, subjects) VALUES (?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (Teacher teacher : teachers) {
                pstmt.setString(1, teacher.teacherName);
                pstmt.setString(2, String.join(",", teacher.getSubjects()));  // join subjects as CSV
                pstmt.executeUpdate();
            }
            connection.commit();  // Commit the transaction
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                connection.rollback();  // Rollback in case of an error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Insert Students
    public void insertStudents(List<Student> students) {
        try {
            String query = "INSERT INTO students (batch_name, capacity, subjects) VALUES (?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (Student student : students) {
                pstmt.setString(1, student.batchName);
                pstmt.setInt(2, student.capacity);
                pstmt.setString(3, String.join(",", student.getSubjects()));  // join subjects as CSV
                pstmt.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert Classrooms
    public void insertClassrooms(List<ClassRoom> classrooms) {
        try {
            String query = "INSERT INTO classrooms (classroom_name, capacity, is_lab) VALUES (?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (ClassRoom classroom : classrooms) {
                pstmt.setString(1, classroom.className);
                pstmt.setInt(2, classroom.capacity);
                pstmt.setBoolean(3, classroom.isLab);
                pstmt.executeUpdate();



            }
            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert Teacher Schedules
    public void insertTeacherSchedules(List<Teacher> teachers) {
        try {
            String query = "INSERT INTO teacher_schedule (teacher_name, day, time_slot, batch_name, classroom_name) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (Teacher teacher : teachers) {
                for (Map.Entry<DayTimeSlot, Teacher.TeacherSession> entry : teacher.teacherSchedule.entrySet()) {
                    DayTimeSlot slot = entry.getKey();
                    Teacher.TeacherSession session = entry.getValue();

                    pstmt.setString(1, teacher.teacherName);
                    pstmt.setString(2, slot.getDay());  // Use getDay() method for day
                    pstmt.setString(3, String.valueOf(slot.getTimeSlot()));  // Ensure time_slot is a string
                    pstmt.setString(4, session.batchName);
                    pstmt.setString(5, session.classroomName);
                    pstmt.executeUpdate();
                }
            }
            connection.commit();  // Commit the transaction
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                connection.rollback();  // Rollback in case of an error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Insert Student Schedules
    public void insertStudentSchedules(List<Student> students) {
        try {
            String query = "INSERT INTO student_schedule (batch_name, day, time_slot, teacher_name, classroom_name) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (Student student : students) {
                for (Map.Entry<DayTimeSlot, Student.StudentSession> entry : student.schedule.entrySet()) {
                    DayTimeSlot slot = entry.getKey();
                    Student.StudentSession session = entry.getValue();

                    pstmt.setString(1, student.batchName);
                    pstmt.setString(2, slot.getDay());  // Use getDay() method for day
                    pstmt.setString(3, String.valueOf(slot.getTimeSlot()));  // Ensure time_slot is a string
                    pstmt.setString(4, session.teacherName);
                    pstmt.setString(5, session.classroomName);
                    pstmt.executeUpdate();
                }
            }
            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert Classroom Schedules
    public void insertClassroomSchedules(List<ClassRoom> classrooms) {
        try {
            String query = "INSERT INTO classroom_schedule (classroom_name, day, time_slot, teacher_name, batch_name) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);

            for (ClassRoom classroom : classrooms) {
                for (Map.Entry<DayTimeSlot, ClassRoom.ClassRoomSession> entry : classroom.classSchedule.entrySet()) {
                    DayTimeSlot slot = entry.getKey();
                    ClassRoom.ClassRoomSession session = entry.getValue();

                    pstmt.setString(1, classroom.className);
                    pstmt.setString(2, slot.getDay());  // Use getDay() method for day
                    pstmt.setString(3, String.valueOf(slot.getTimeSlot()));  // Ensure time_slot is a string
                    pstmt.setString(4, session.teacherName);
                    pstmt.setString(5, session.batchName);
                    pstmt.executeUpdate();
                }
            }
            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Close connection
    public void close() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
