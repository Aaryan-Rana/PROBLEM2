//STUDENT RECORD FILE MANAGER

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Problem4 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Student> students = readRecords();
        int choice;
        while (true) {
            System.out.println("\n===== STUDENT RECORD FILE MANAGER =====");
            System.out.println("1. ADD STUDENT RECORD");
            System.out.println("2. VIEW ALL RECORDS");
            System.out.println("3. SEARCH STUDENT BY ID");
            System.out.println("4. EXIT");

            choice = readInt("ENTER YOUR CHOICE: ");
            switch (choice) {
                case 1:
                    Student s = addStudent();
                    if (saveStudent(s)) {
                        students.add(s);
                        System.out.println("RECORD ADDED SUCCESSFULLY!");
                    }
                    break;
                case 2:
                    students = readRecords();
                    viewRecords(students);
                    break;
                case 3:
                    students = readRecords();
                    int searchId = readInt("ENTER STUDENT ID TO SEARCH: ");
                    searchStudent(students, searchId);
                    break;
                case 4:
                    System.out.println("THANK YOU! PROGRAM EXITED.");
                    sc.close();
                    return;
                default:
                    System.out.println("INVALID CHOICE! TRY AGAIN.");
            }
        }
    }

    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());
                if (value > 0) {
                    return value;
                }
                System.out.println("ENTER A POSITIVE NUMBER!");
            } catch (NumberFormatException e) {
                System.out.println("INVALID INPUT! NUMBERS ONLY.");
            }
        }
    }

    static Student addStudent() {
        System.out.println("\n----- ADD STUDENT -----");
        int id = readInt("ENTER STUDENT ID: ");

        System.out.print("ENTER STUDENT NAME: ");
        String name = sc.nextLine();

        System.out.print("ENTER STUDENT EMAIL: ");
        String email = sc.nextLine();

        System.out.print("ENTER STUDENT COURSE: ");
        String course = sc.nextLine();

        return new Student(id, name, email, course);
    }

    static boolean saveStudent(Student s) {
        try {
            FileWriter fw = new FileWriter("students.txt", true);
            fw.write(s.toCSV() + "\n");
            fw.close();
            return true;
        } catch (IOException e) {
            System.out.println("ERROR SAVING FILE: " + e.getMessage());
            return false;
        }
    }

    static ArrayList<Student> readRecords() {
        ArrayList<Student> students = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("students.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);
                        Student s = new Student(
                                id, data[1], data[2], data[3]);
                        students.add(s);
                    } catch (NumberFormatException e) {
                        System.out.println("INVALID ID IN FILE. RECORD SKIPPED.");
                    }
                } else {
                    System.out.println("INVALID RECORD FORMAT. RECORD SKIPPED.");
                }
            }
            br.close();
        } catch (IOException e) {
        }
        return students;
    }

    static void viewRecords(ArrayList<Student> students) {
        System.out.println("\n----- ALL STUDENT RECORDS -----");
        if (students.isEmpty()) {
            System.out.println("NO STUDENT RECORDS FOUND.");
        } else {
            for (Student s : students) {
                s.display();
            }
        }
    }

    static void searchStudent(ArrayList<Student> students, int searchId) {
        boolean found = false;
        for (Student s : students) {
            if (s.id == searchId) {
                System.out.println("\nSTUDENT RECORD FOUND:");
                s.display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("STUDENT RECORD NOT FOUND.");
        }
    }
}

class Student {
    int id;
    String name;
    String email;
    String course;
    
    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    String toCSV() {
        return id + "," + name + "," + email + "," + course;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("STUDENT ID: " + id);
        System.out.println("STUDENT NAME: " + name);
        System.out.println("STUDENT EMAIL: " + email);
        System.out.println("STUDENT COURSE: " + course);
        System.out.println("----------------------------");
    }
}
