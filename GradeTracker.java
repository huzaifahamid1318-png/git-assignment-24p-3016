public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Huzaifa", "24p-3016", new double[]{85, 90, 88});
        Student s2 = new Student("Ali", "24p-3017", new double[]{78, 82, 80});
        Student s3 = new Student("Sara", "24p-3018", new double[]{92, 95, 91});

        System.out.println(s1.name + " Average: " + s1.average());
        System.out.println(s2.name + " Average: " + s2.average());
        System.out.println(s3.name + " Average: " + s3.average());
    }
}