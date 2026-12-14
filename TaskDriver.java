/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taskdriver;

/**
 *
 * @author jsumma2027
 */

import java.util.ArrayList;
import java.util.Scanner;

public class TaskDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        boolean running = true;
        while (running) {
            System.out.println("\n--- Student & Course Manager ---");
            System.out.println("1. Add a student");
            System.out.println("2. Set a course test score");
            System.out.println("3. View student scores, average, and details");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent(scanner, students);
                    break;
                case 2:
                    updateScore(scanner, students);
                    break;
                case 3:
                    viewStudentDetails(scanner, students);
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void addStudent(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter first name: ");
        String first = scanner.nextLine();
        System.out.print("Enter last name: ");
        String last = scanner.nextLine();

        System.out.print("Enter Course 1 name: ");
        String c1Name = scanner.nextLine();
        System.out.print("Enter Course 2 name: ");
        String c2Name = scanner.nextLine();
        System.out.print("Enter Course 3 name: ");
        String c3Name = scanner.nextLine();

        Course c1 = new Course(c1Name);
        Course c2 = new Course(c2Name);
        Course c3 = new Course(c3Name);

        Student student = new Student(first, last, c1, c2, c3);
        students.add(student);
        System.out.println("Added student with test scores initialized to 0.");
    }

    private static void updateScore(Scanner scanner, ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int index = selectStudent(scanner, students);
        if (index < 0) return;

        Student student = students.get(index);
        System.out.print("Which course (1, 2, or 3)? ");
        int courseNum = scanner.nextInt();
        System.out.print("Enter new test score: ");
        int score = scanner.nextInt();
        scanner.nextLine();

        student.setTestScore(courseNum, score);
        System.out.println("Updated score. Current Course " + courseNum + " score: "
                + student.getTestScore(courseNum));
    }

    private static void viewStudentDetails(Scanner scanner, ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int index = selectStudent(scanner, students);
        if (index < 0) return;

        Student student = students.get(index);
        System.out.println("\n" + student);
    }

    private static int selectStudent(Scanner scanner, ArrayList<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getFirstName()
                    + " " + students.get(i).getLastName());
        }
        System.out.print("Select student number: ");
        int num = scanner.nextInt();
        scanner.nextLine();

        if (num < 1 || num > students.size()) {
            System.out.println("Invalid student selection.");
            return -1;
        }
        return num - 1;
    }
}

class Student {
    private String firstName;
    private String lastName;
    private Course course1;
    private Course course2;
    private Course course3;

    public Student() {
        this.firstName = "";
        this.lastName = "";
        initDefaultCourses();
    }

    public Student(String first, String last) {
        this.firstName = first;
        this.lastName = last;
        initDefaultCourses();
    }

    public Student(String first, String last, Course c1, Course c2, Course c3) {
        this.firstName = first;
        this.lastName = last;
        this.course1 = (c1 != null) ? c1 : new Course("Course 1");
        this.course2 = (c2 != null) ? c2 : new Course("Course 2");
        this.course3 = (c3 != null) ? c3 : new Course("Course 3");
    }

    private void initDefaultCourses() {
        this.course1 = new Course("Course 1");
        this.course2 = new Course("Course 2");
        this.course3 = new Course("Course 3");
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Course getCourse1() {
        return course1;
    }

    public Course getCourse2() {
        return course2;
    }

    public Course getCourse3() {
        return course3;
    }

    public void setTestScore(int courseNumber, int score) {
        switch (courseNumber) {
            case 1:
                course1.setTestScore(score);
                break;
            case 2:
                course2.setTestScore(score);
                break;
            case 3:
                course3.setTestScore(score);
                break;
            default:
                System.out.println("Invalid course number. Use 1, 2, or 3.");
        }
    }

    public int getTestScore(int courseNumber) {
        switch (courseNumber) {
            case 1:
                return course1.getTestScore();
            case 2:
                return course2.getTestScore();
            case 3:
                return course3.getTestScore();
            default:
                System.out.println("Invalid course number. Use 1, 2, or 3.");
                return 0;
        }
    }

    public double getAverage() {
        int total = course1.getTestScore() + course2.getTestScore() + course3.getTestScore();
        return total / 3.0;
    }

    @Override
    public String toString() {
        return "Student: " + firstName + " " + lastName + "\n"
                + "  - " + course1 + "\n"
                + "  - " + course2 + "\n"
                + "  - " + course3 + "\n"
                + String.format("  Average Score: %.2f", getAverage());
    }
}

class Course {
    private String courseName;
    private int testScore;

    public Course() {
        this.courseName = "Untitled Course";
        this.testScore = 0;
    }

    public Course(String name) {
        this.courseName = (name != null && !name.isEmpty()) ? name : "Untitled Course";
        this.testScore = 0;
    }

    public Course(String name, int score) {
        this.courseName = (name != null && !name.isEmpty()) ? name : "Untitled Course";
        setTestScore(score);
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String name) {
        if (name != null && !name.isEmpty()) {
            this.courseName = name;
        }
    }

    public void setTestScore(int score) {
        this.testScore = score;
    }

    public int getTestScore() {
        return testScore;
    }

    @Override
    public String toString() {
        return courseName + " | Test Score: " + testScore;
    }
}
