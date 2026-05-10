package app;

public class GROUPMEMBER {

    private String studentID;
    private String name;
    private String subtask;

   public GROUPMEMBER( String studentID, String name, String subtask ) {
       this.studentID = studentID;
       this.name = name;
       this.subtask = subtask;
   }

   public String getStudentID() {
      return studentID;
   }

   public String getName() {
      return name;
   }
    public String getSubtask() {
        return subtask;
    }
}
