package Task3_UniqueCourses;



import java.util.HashSet;

public class UniqueCourses {
    public static void main(String[] args) {

        HashSet<String> courses = new HashSet<>();

        courses.add("Java");
        courses.add("Python");
        courses.add("C");
        courses.add("C++");
        courses.add("JavaScript");
        courses.add("SQL");
        courses.add("HTML");

        // Duplicate entries
        courses.add("Java");
        courses.add("Python");

        System.out.println("Unique Courses:");
        for (String course : courses) {
            System.out.println(course);
        }

        System.out.println("\nTotal Unique Courses: " + courses.size());

        String search = "Java";

        if (courses.contains(search)) {
            System.out.println(search + " course is available.");
        } else {
            System.out.println(search + " course is not available.");
        }
    }
}

