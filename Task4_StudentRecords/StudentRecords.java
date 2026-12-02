package Task4_StudentRecords;


import java.util.HashMap;

public class StudentRecords {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Arun");
        students.put(102, "Vinay");
        students.put(103, "Rahul");
        students.put(104, "Priya");
        students.put(105, "Kiran");

        System.out.println("All Student Records:");
        System.out.println(students);

        // Search using Student ID
        int searchId = 102;

        if (students.containsKey(searchId)) {
            System.out.println("\nStudent Found: "
                    + students.get(searchId));
        } else {
            System.out.println("\nStudent ID not found.");
        }

        // Remove a record
        students.remove(103);

        System.out.println("\nUpdated Student Records:");

        for (Integer id : students.keySet()) {
            System.out.println("ID: " + id
                    + " Name: " + students.get(id));
        }
    }
}

