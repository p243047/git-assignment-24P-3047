public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "24P-0001", new int[]{80, 75, 90});
        Student s2 = new Student("Sara", "24P-0002", new int[]{92, 88, 95});
        Student s3 = new Student("Ahmed", "24P-0003", new int[]{60, 70, 65});

        System.out.println(s1.getName() + " average: " + s1.average());
        System.out.println(s2.getName() + " average: " + s2.average());
        System.out.println(s3.getName() + " average: " + s3.average());
    }
}
