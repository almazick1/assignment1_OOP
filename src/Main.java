public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Aibek Nurlanov", "S001", "Computer Science");
        Student s2 = new Student("Madina Kassymova", "S002", "Software Engineering");
        Student s3 = new Student("Daniyar Alimov", "S003", "Data Science");
        Student s4 = new Student("Aruzhan Serikova", "S004", "Cybersecurity");
        Student s5 = new Student("Timur Akhmetov", "S005", "Information Systems");

        s1.updateGPA(3.85);
        s1.addCredits(45);

        s2.updateGPA(3.92);
        s2.addCredits(60);

        s3.updateGPA(3.10);
        s3.addCredits(30);

        s4.updateGPA(3.55);
        s4.addCredits(75);

        s5.updateGPA(2.95);
        s5.addCredits(40);

        System.out.println("=== Student List ===");
        Student[] studentArray = {s1, s2, s3, s4, s5};
        for (Student s : studentArray) {
            System.out.println(s);
        }

        System.out.println("\n=== Course Management ===");
        Course oopCourse = new Course("Object-Oriented Programming", "Dr. Askarov", 5);
        for (int i = 0; i < studentArray.length; i++) {
            oopCourse.addStudent(studentArray[i], i);
        }

        System.out.println(oopCourse);
        System.out.println("Course Average GPA: " + String.format("%.2f", oopCourse.courseAverageGPA()));
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Array Data Processing ===");
        Student topGPAStudent = getTopStudent(studentArray);
        int honorsCount = countHonors(studentArray);
        int totalEarnedCredits = totalCredits(studentArray);

        System.out.println("Top GPA Student: " + topGPAStudent);
        System.out.println("Number of Honors Students (GPA >= 3.5): " + honorsCount);
        System.out.println("Total Credits Earned by All Students: " + totalEarnedCredits);
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student best = null;
        for (Student s : arr) {
            if (s != null) {
                if (best == null || s.getGpa() > best.getGpa()) {
                    best = s;
                }
            }
        }
        return best;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }
        return sum;
    }
}
