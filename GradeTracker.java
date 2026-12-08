public class GradeTracker {
    public static void main(String[] args) {
        Student student1 = new Student("Abdul Saboor Khan", "24P-3006", 88);
        Student student2 = new Student("Ali Ahmed", "24P-3007", 76);
        Student student3 = new Student("Sara Khan", "24P-3008", 93);

        System.out.println(student1.getName() + ": " + student1.average());
        System.out.println(student2.getName() + ": " + student2.average());
        System.out.println(student3.getName() + ": " + student3.average());
    }
}
