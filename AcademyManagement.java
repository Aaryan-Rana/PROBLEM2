//ACADEMY PEOPLE AND ROLE MANAGEMENT

class Person {

    private String name;
    private String email;
    private String phone;

    Person(String name, String email, String phone) {

        if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Name and email cannot be blank!");
        }

        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Display method
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}

class Student extends Person {

    private String studentId;
    private String enrolledCourse;

    Student(String name, String email, String phone,
            String studentId, String enrolledCourse) {

        super(name, email, phone);

        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    @Override
    void displayDetails() {

        System.out.println("\n--- Student Details ---");

        super.displayDetails();

        System.out.println("Student ID: " + studentId);
        System.out.println("Course: " + enrolledCourse);
    }
}

class Trainer extends Person {

    private String trainerId;
    private String specialization;

    Trainer(String name, String email, String phone,
            String trainerId, String specialization) {

        super(name, email, phone);

        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    @Override
    void displayDetails() {

        System.out.println("\n--- Trainer Details ---");

        super.displayDetails();

        System.out.println("Trainer ID: " + trainerId);
        System.out.println("Specialization: " + specialization);
    }
}

public class AcademyManagement {

    public static void main(String[] args) {

        try {

            // Creating two students
            Student s1 = new Student(
                    "Rahul",
                    "rahul@gmail.com",
                    "9876543210",
                    "S101",
                    "Java");

            Student s2 = new Student(
                    "Priya",
                    "priya@gmail.com",
                    "9876543211",
                    "S102",
                    "Python");

            // Creating two trainers
            Trainer t1 = new Trainer(
                    "Amit",
                    "amit@gmail.com",
                    "9876543212",
                    "T101",
                    "Java Programming");

            Trainer t2 = new Trainer(
                    "Sneha",
                    "sneha@gmail.com",
                    "9876543213",
                    "T102",
                    "Database");

            // Display student details
            s1.displayDetails();
            s2.displayDetails();

            // Display trainer details
            t1.displayDetails();
            t2.displayDetails();

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Data: " + e.getMessage());
        }
    }
}
