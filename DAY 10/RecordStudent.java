public class RecordStudent {
    String rollno;
    String name;
    String dept;
    String batch;
    public RecordStudent(String rollNo, String name, String dept, String batch) {
        this.rollno = rollNo;
        this.name = name;
        this.dept = dept;
        this.batch = batch;
    }
    void display() {
        System.out.println("Student Record");
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("Batch: " + batch);
    }
    public static void main(String[] args) {
        RecordStudent s1 = new RecordStudent("101", "Arun", "CSE", "2025");
        s1.display();
    }
}
