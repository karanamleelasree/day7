public class Main {
    public static void main(String[] args) throws Exception {

        ResultDAO dao = new ResultDAO();

        StudentResult s1 = new StudentResult(1, 101, "Ravi", "Java", 92, "Pass");
        StudentResult s2 = new StudentResult(2, 101, "Ravi", "Python", 85, "Pass");
        StudentResult s3 = new StudentResult(3, 102, "Sita", "Java", 78, "Pass");
        StudentResult s4 = new StudentResult(4, 103, "Kiran", "SQL", 65, "Pass");
        StudentResult s5 = new StudentResult(5, 104, "Priya", "Java", 30, "Fail");

        dao.insertResult(s1);
        dao.insertResult(s2);
        dao.insertResult(s3);
        dao.insertResult(s4);
        dao.insertResult(s5);

        dao.retrieveResults(101);

        dao.updateMarks(4, 88);

        dao.displayAbove80();

        dao.calculateAverage();

        dao.displayHighestMarks();
    }
}