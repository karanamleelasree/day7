public interface ResultOperations {
    void insertResult(StudentResult s) throws Exception;
    void retrieveResults(int studentId) throws Exception;
    void updateMarks(int resultId, int marks) throws Exception;
    void deleteResult(int resultId) throws Exception;
}