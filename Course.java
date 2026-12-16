public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int capacity) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (capacity > 0) {
            this.students = new Student[capacity];
        } else {
            System.out.println("Warning: Invalid capacity. Defaulting to 10.");
            this.students = new Student[10];
        }
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: Cannot add a null student.");
            return;
        }
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: Index " + index + " is out of bounds for course " + courseName);
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        return (count == 0) ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student topStudent = null;

        for (Student s : students) {
            if (s != null) {
                if (topStudent == null || s.getCredits() > topStudent.getCredits()) {
                    topStudent = s;
                }
            }
        }

        return topStudent;
    }

    @Override
    public String toString() {
        int enrolledCount = 0;
        for (Student s : students) {
            if (s != null) {
                enrolledCount++;
            }
        }

        return String.format("Course[Name='%s', Instructor='%s', Enrolled=%d/%d, Average GPA=%.2f]",
                courseName, instructor, enrolledCount, students.length, courseAverageGPA());
    }
}
