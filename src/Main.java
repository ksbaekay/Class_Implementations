public class Main {
    public static void main(String[] args) {
        Student s = new Student("Aimerey", "123", "CS");
        s.updateGPA(3.8);
        s.addCredits(30);
        System.out.println(s);
        System.out.println(s.isHonors());

        Course c = new Course("OOP", "Mr. Ivanov", 3);
        c.addStudent(s, 0);
        System.out.println(c);
        System.out.println(c.courseAverageGPA());
        System.out.println(c.highestCreditStudent());
    }
}