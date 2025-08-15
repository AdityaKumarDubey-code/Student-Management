import java.util.*;
import java.io.*;

class Student implements Serializable {
    String name;
    int rollNo;
    int[] marks = new int[5];

    Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    int getTotalMarks() {
        int total = 0;
        for (int mark : marks)
            total += mark;
        return total;
    }

    float getAverage() {
        return getTotalMarks() / 5.0f;
    }

    String getGrade() {
        float avg = getAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else return "Fail";
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Total: " + getTotalMarks());
        System.out.println("Average: " + getAverage());
        System.out.println("Grade: " + getGrade());
        System.out.println("---------------");
    }
}

public class prStudent {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> studentList = new ArrayList<>();
    static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n----- Student Result Management -----");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student by Roll No");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addStudent(); break;
                case 2: displayAll(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: saveToFile(); System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        int[] marks = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
        studentList.add(new Student(name, roll, marks));
        System.out.println("Student added successfully.");
        saveToFile();
    }

    static void displayAll() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : studentList)
            s.display();
    }

    static void searchStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();
        boolean found = false;
        for (Student s : studentList) {
            if (s.rollNo == roll) {
                s.display();
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("Student with Roll No " + roll + " not found.");
    }

    static void deleteStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();
        Iterator<Student> itr = studentList.iterator();
        boolean found = false;
        while (itr.hasNext()) {
            Student s = itr.next();
            if (s.rollNo == roll) {
                itr.remove();
                System.out.println("Student with Roll No " + roll + " deleted.");
                found = true;
                saveToFile();
                break;
            }
        }
        if (!found)
            System.out.println("Student with Roll No " + roll + " not found.");
    }

    static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(studentList);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            studentList = (ArrayList<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
