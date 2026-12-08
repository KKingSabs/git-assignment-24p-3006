public class Student {
    private String name;
    private String rollNumber;
    private double marks;

    public Student(String name, String rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double average() {
        return marks;
    }
}
