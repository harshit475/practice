import Assignment2_Transaction.Transaction;

import java.util.List;

public class BuilderDesignPattern {

    public static void main(String[] args) {
        Transaction txn = new Transaction.TransactionBuilder("txn1", "cust1", (int) 1000.0)
                .setCurrency("INR")
                .setNotes("Test payment")
                .build();

        Student st = new Student.StudentBuilder(1).setName("Harshit").setSubject(List.of("Maths","Chemistry")).build();

        System.out.println(st.getId());
        System.out.println(st.getName());
        System.out.println(st.getSubject());
    }
}

class Student{
    private final int id;
    private final String name;
    private final List<String> subject;

    private Student(int id, String name, List<String> subject){
        this.id = id;
        this.name = name;
        this.subject = List.copyOf(subject);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubject() {
        return subject;
    }

    static class StudentBuilder {
        private final int id;
        private String name;
        private List<String> subject;

        StudentBuilder(int id){
            this.id = id;
        }

        StudentBuilder setName(String name){
            this.name = name;
            return this;
        }

        StudentBuilder setSubject(List<String> subject){
            this.subject = List.copyOf(subject);
            return this;
        }

        Student build(){
            return new Student(id, name, subject);
        }

    }
}
