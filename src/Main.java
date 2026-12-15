public class Main {
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aziza", "2601", "Computer Science");
        Student s2 = new Student("Maria", "2602", "Computer Science");
        Student s3 = new Student("Aiym", "2603", "Software Engineering");
        Student s4 = new Student("Ayaulym", "2604", "Software Engineering");
        Student s5 = new Student("Aigul", "2605", "Data Science");

        s1.updateGPA(3.8);
        s1.addCredits(30);
        s2.updateGPA(3.2);
        s2.addCredits(24);
        s3.updateGPA(3.9);
        s3.addCredits(36);
        s4.updateGPA(2.9);
        s4.addCredits(27);
        s5.updateGPA(3.6);
        s5.addCredits(33);

        System.out.println("=== Students ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Student[] arr = {s1, s2, s3, s4, s5};

        System.out.println();
        System.out.println("=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(arr));
        System.out.println("Honors students: " + countHonors(arr));
        System.out.println("Total credits: " + totalCredits(arr));

        Course course = new Course("Object-Oriented Programming", "Mr. Ivanov", 5);
        for (int i = 0; i < arr.length; i++) {
            course.addStudent(arr[i], i);
        }

        System.out.println();
        System.out.println("=== Course ===");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());
    }
}