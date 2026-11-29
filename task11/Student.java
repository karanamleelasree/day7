public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;

    public Student(int studentId, String studentName, String department, int age, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println(studentId + " | " + studentName + " | " +
                           department + " | " + age + " | " + marks);
    }
}