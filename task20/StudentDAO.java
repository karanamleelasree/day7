package dao;

import java.sql.*;
import java.util.*;
import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO {
    ArrayList<Student> students = new ArrayList<Student>();
    ArrayList<StudentMarks> marksList = new ArrayList<StudentMarks>();

    HashSet<String> departments = new HashSet<String>();
    HashMap<Integer, String> studentMap = new HashMap<Integer, String>();
    TreeSet<Integer> uniqueMarks = new TreeSet<Integer>();

    public void loadData() throws Exception {
        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        students.clear();
        departments.clear();
        studentMap.clear();

        while (rs.next()) {
            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age")
            );

            students.add(s);
            departments.add(s.getDepartment());
            studentMap.put(s.getStudentId(), s.getStudentName());
        }

        Statement st2 = con.createStatement();
        ResultSet rs2 = st2.executeQuery("SELECT * FROM marks");

        marksList.clear();
        uniqueMarks.clear();

        while (rs2.next()) {
            StudentMarks sm = new StudentMarks(
                rs2.getInt("mark_id"),
                rs2.getInt("student_id"),
                rs2.getString("subject"),
                rs2.getInt("marks")
            );

            marksList.add(sm);
            uniqueMarks.add(sm.getMarks());
        }

        con.close();
    }

    public void displayStudents() {
        System.out.println("\nAll Students:");
        for (Student s : students) {
            s.display();
        }
    }

    public void searchStudent(int id) {
        if (studentMap.containsKey(id)) {
            System.out.println("Student Found: " + studentMap.get(id));
        } else {
            System.out.println("Student not found");
        }
    }

    public void displayDepartments() {
        System.out.println("\nUnique Departments:");
        for (String d : departments) {
            System.out.println(d);
        }
    }

    public void displayUniqueMarks() {
        System.out.println("\nUnique Marks in Ascending Order:");
        for (int m : uniqueMarks) {
            System.out.println(m);
        }
    }

    public void calculateAverage() {
        if (marksList.isEmpty()) {
            System.out.println("No marks available");
            return;
        }

        int total = 0;

        for (StudentMarks sm : marksList) {
            total += sm.getMarks();
        }

        double average = (double) total / marksList.size();

        System.out.println("\nAverage Marks: " + average);
    }

    public void displayAbove80() {
        System.out.println("\nStudents Scoring Above 80:");

        for (StudentMarks sm : marksList) {
            if (sm.getMarks() > 80) {
                String name = studentMap.get(sm.getStudentId());

                System.out.println(name + " " +
                    sm.getSubject() + " " + sm.getMarks());
            }
        }
    }

    public void updateMarks(int markId, int newMarks) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE marks SET marks=? WHERE mark_id=?"
        );

        ps.setInt(1, newMarks);
        ps.setInt(2, markId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (StudentMarks sm : marksList) {
                if (sm.getMarkId() == markId) {
                    sm.setMarks(newMarks);
                    break;
                }
            }

            rebuildUniqueMarks();

            System.out.println("Marks updated successfully");
        } else {
            System.out.println("Mark record not found");
        }

        con.close();
    }

    public void rebuildUniqueMarks() {
        uniqueMarks.clear();

        for (StudentMarks sm : marksList) {
            uniqueMarks.add(sm.getMarks());
        }
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps1 = con.prepareStatement(
            "DELETE FROM marks WHERE student_id=?"
        );

        ps1.setInt(1, id);
        ps1.executeUpdate();

        PreparedStatement ps2 = con.prepareStatement(
            "DELETE FROM students WHERE student_id=?"
        );

        ps2.setInt(1, id);
        int rows = ps2.executeUpdate();

        if (rows > 0) {
            students.removeIf(s -> s.getStudentId() == id);
            marksList.removeIf(sm -> sm.getStudentId() == id);
            studentMap.remove(id);

            departments.clear();

            for (Student s : students) {
                departments.add(s.getDepartment());
            }

            rebuildUniqueMarks();

            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student not found");
        }

        con.close();
    }

    public void displayAcademicReport() {
        System.out.println("\n========== ACADEMIC REPORT ==========");

        for (Student s : students) {
            System.out.println("\nStudent ID: " + s.getStudentId());
            System.out.println("Name: " + s.getStudentName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Age: " + s.getAge());

            int total = 0;
            int count = 0;

            for (StudentMarks sm : marksList) {
                if (sm.getStudentId() == s.getStudentId()) {
                    System.out.println(sm.getSubject() + ": " + sm.getMarks());
                    total += sm.getMarks();
                    count++;
                }
            }

            if (count > 0) {
                double average = (double) total / count;
                System.out.println("Total Marks: " + total);
                System.out.println("Average: " + average);
            }
        }
    }

    public void displayCollectionSizes() {
        System.out.println("\nTotal Students: " + students.size());
        System.out.println("Total Departments: " + departments.size());
        System.out.println("Total Mark Records: " + marksList.size());
        System.out.println("Unique Marks: " + uniqueMarks.size());
    }
}