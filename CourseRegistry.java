//COURSE ENROLLMENT REGISTRY

import java.util.*;

class Student {

    private String studentId;
    private String name;
    private String email;
    private String course;

    Student(String studentId, String name,
            String email, String course) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("----------------------");
    }
}

public class CourseRegistry {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        HashSet<String> emails = new HashSet<>();

        HashMap<String, Student> studentMap = new HashMap<>();

        int choice;

        do {

            System.out.println("\n===== COURSE ENROLMENT REGISTRY =====");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Show Total Count");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine().trim();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine().trim();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine().trim();

                    if (id.isEmpty() || name.isEmpty() ||
                            email.isEmpty() || course.isEmpty()) {

                        System.out.println("Fields cannot be blank!");
                        break;
                    }

                    // Check duplicate ID
                    if (studentMap.containsKey(id)) {

                        System.out.println("Student ID already exists!");
                        break;
                    }

                    // Check duplicate email
                    if (emails.contains(email.toLowerCase())) {

                        System.out.println("Email already exists!");
                        break;
                    }

                    Student s = new Student(id, name, email, course);

                    students.add(s);

                    emails.add(email.toLowerCase());

                    studentMap.put(id, s);

                    System.out.println("Student added successfully!");

                    break;

                case 2:

                    if (students.isEmpty()) {

                        System.out.println("No students found!");

                    } else {

                        System.out.println("\n--- Student List ---");

                        for (Student st : students) {
                            st.display();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    String searchId = sc.nextLine().trim();

                    if (studentMap.containsKey(searchId)) {

                        Student found = studentMap.get(searchId);

                        System.out.println("\nStudent Found:");
                        found.display();

                    } else {

                        System.out.println("Student not found!");
                    }

                    break;

                case 4:

                    System.out.println(
                            "Total Students: " + students.size());

                    break;

                case 5:

                    System.out.println("Exiting program...");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
