import java.io.*;
import java.util.*;

class Student {
    int rollNo;
    String name;
    String email;
    String course;
    double marks;

    public Student(int rollNo, String name, String email, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + "," + name + "," + email + "," + course + "," + marks;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }
}

// ===============================================
// File Utility Class
// ===============================================
class FileUtil {

    public static ArrayList<Student> readStudents(String fileName) {
        ArrayList<Student> list = new ArrayList<>();

        File file = new File(fileName);
        System.out.println("File Exists: " + file.exists());
        System.out.println("File Size: " + file.length() + " bytes");

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int roll = Integer.parseInt(data[0]);
                String name = data[1];
                String email = data[2];
                String course = data[3];
                double marks = Double.parseDouble(data[4]);

                Student s = new Student(roll, name, email, course, marks);
                list.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return list;
    }

    public static void writeStudents(String fileName, ArrayList<Student> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : list) {
                bw.write(s.toString());
                bw.newLine();
            }

        } catch (Exception e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // RandomAccessFile demonstration
    public static void randomRead(String fileName) {
        try (RandomAccessFile raf = new RandomAccessFile(fileName, "r")) {
            System.out.println("\nReading first 50 bytes randomly:");
            byte[] buffer = new byte[50];
            raf.read(buffer);
            System.out.println(new String(buffer));
        } catch (Exception e) {
            System.out.println("Random file read error.");
        }
    }
}

// ===============================================
// Student Manager Class
// ===============================================
class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void loadFromFile() {
        students = FileUtil.readStudents("students.txt");

        if (students.isEmpty()) {
            System.out.println("No students found in file.");
            return;
        }

        System.out.println("Loaded students from file:");
        for (Student s : students) {
            s.display();
            System.out.println();
        }
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void viewAll() {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            s.display();
            System.out.println();
        }
    }

    public void searchByName(String name) {
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteByName(String name) {
        Iterator<Student> it = students.iterator();
        boolean removed = false;

        while (it.hasNext()) {
            if (it.next().name.equalsIgnoreCase(name)) {
                it.remove();
                removed = true;
            }
        }

        if (removed) System.out.println("Deleted successfully.");
        else System.out.println("Student not found.");
    }

    public void sortByMarks() {
        students.sort(new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.marks, s1.marks);
            }
        });

        System.out.println("Sorted Student List by Marks:");
        viewAll();
    }
}

// ===============================================
// MAIN CLASS
// ===============================================
public class StudentRecordSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Load Students
        manager.loadFromFile();

        // Show File Attributes using File class
        FileUtil.randomRead("students.txt");

        while (true) {
            System.out.println("\n===== Capstone Student Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by Name");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Save and Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    Student s = new Student(roll, name, email, course, marks);
                    manager.addStudent(s);
                    break;

                case 2:
                    manager.viewAll();
                    break;

                case 3:
                    System.out.print("Enter Name to Search: ");
                    manager.searchByName(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Name to Delete: ");
                    manager.deleteByName(sc.nextLine());
                    break;

                case 5:
                    manager.sortByMarks();
                    break;

                case 6:
                    FileUtil.writeStudents("students.txt", manager.students);
                    System.out.println("Records saved. Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
