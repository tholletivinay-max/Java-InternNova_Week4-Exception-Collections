package Task6_StudentRecordManager;


import java.util.*;

public class StudentRecordManager {

    static class Student {
        int id;
        String name;
        String course;
        int age;

        Student(int id, String name, String course, int age) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.age = age;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("ID: ").append(id);
            sb.append(" | Name: ").append(name);
            sb.append(" | Course: ").append(course);
            sb.append(" | Age: ").append(age);
            return sb.toString();
        }
    }

    static HashMap<Integer, Student> students = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }

    static void addStudent() {
        int id = readInt("Enter Student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Course: ");
        String course = sc.nextLine().trim();

        int age = readInt("Enter Age: ");

        if (name.isEmpty() || course.isEmpty() || age <= 0) {
            System.out.println("Invalid student details!");
            return;
        }

        Student s = new Student(id, name, course, age);
        students.put(id, s);

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== Student Records =====");

        StringBuilder output = new StringBuilder();

        for (Student s : students.values()) {
            output.append(s).append("\n");
        }

        System.out.println(output);
    }

    static void searchStudent() {
        int id = readInt("Enter Student ID to search: ");

        Student s = students.get(id);

        if (s != null) {
            System.out.println("Student Found:");
            System.out.println(s);
        } else {
            System.out.println("Student not found!");
        }
    }

    static void removeStudent() {
        int id = readInt("Enter Student ID to remove: ");

        if (students.containsKey(id)) {
            students.remove(id);
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Invalid Student ID!");
        }
    }

    static void displayUniqueCourses() {
        HashSet<String> courses = new HashSet<>();

        for (Student s : students.values()) {
            courses.add(s.course);
        }

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            System.out.println("\n===== Unique Courses =====");
            for (String course : courses) {
                System.out.println(course);
            }
        }
    }

    public static void main(String[] args) {

        int choice;

        System.out.println("===== STUDENT RECORD MANAGER =====");

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Display Unique Courses");
            System.out.println("6. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    removeStudent();
                    break;

                case 5:
                    displayUniqueCourses();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Record Manager!");
                    break;

                default:
                    System.out.println("Invalid menu choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
