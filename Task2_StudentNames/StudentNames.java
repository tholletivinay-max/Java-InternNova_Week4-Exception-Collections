package Task2_StudentNames;

import java.util.ArrayList;

public class StudentNames {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Vinay");
        students.add("Rahul");
        students.add("Priya");
        students.add("Kiran");

        System.out.println("Student Names:");
        System.out.println(students);

        // Remove a student
        students.remove("Rahul");
        System.out.println("\nAfter removing Rahul:");
        System.out.println(students);

        // Search for a student
        String searchName = "Vinay";

        if (students.contains(searchName)) {
            System.out.println("\n" + searchName + " found.");
        } else {
            System.out.println("\n" + searchName + " not found.");
        }

        System.out.println("\nFinal Student Collection:");
        for (String name : students) {
            System.out.println(name);
        }
    }
}
