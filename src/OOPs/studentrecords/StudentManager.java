package OOPs.studentrecords;

import java.util.*;
import java.io.*;

public class StudentManager {
    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student s) {
        studentList.add(s);
        System.out.println("Student added.");
    }

    public void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public void searchStudent(int rollNo) {
        for (Student s : studentList) {
            if (s.rollNo == rollNo) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int rollNo) {
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            if (it.next().rollNo == rollNo) {
                it.remove();
                System.out.println("Student deleted.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Student s : studentList) {
                bw.write(s.rollNo + "," + s.name + "," + s.age);
                bw.newLine();
            }
            System.out.println("Saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            studentList.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Student s = new Student(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]));
                studentList.add(s);
            }
            System.out.println("Loaded from file.");
        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}

