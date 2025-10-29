package session01.lab02;

import common.ErrorMessage;
import common.InputHelper;
import common.TableDisplay;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class StudentManagement {
    Student[] students = new Student[100];
    int studentCount;

    public static void main(String[] args) throws IllegalAccessException {
        int choice;
        StudentManagement sm = new StudentManagement();

        while (true) {
            System.out.println("\n1.Create a student");
            System.out.println("2.Display all");
            System.out.println("3.Find a student by id");
            System.out.println("4.Update a student by id");
            System.out.println("5.Quit");

            try {
                choice = InputHelper.inputInt("\nEnter your choice: ");
                switch (choice) {
                    case 1 -> sm.createStudent();
                    case 2 -> sm.displayAll();
                    case 3 -> {
                        String id = InputHelper.inputString("\nEnter student ID: ");
                        Student student = sm.findStudentByID(id);
                        Optional<Student> optStudent = Optional.ofNullable(student);

                        if (optStudent.isPresent()) {
                            TableDisplay.displayHeader(Student.class.getDeclaredFields());
                            TableDisplay.displayCell(student);
                        }
                    }
                    case 4 -> {
                        String id = InputHelper.inputString("\nEnter student ID: ");
                        sm.updateStudentByID(id);
                    }
                    case 5 -> {
                        return;
                    }
                }
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void createStudent() {
        String id = InputHelper.inputString("\nEnter student ID: ");

        for (int i = 0; i < studentCount; i++) {
            if (students[i].id.equals(id))
                throw new RuntimeException(ErrorMessage.ID_DUPLICATED.getMessage());
        }

        students[studentCount] = setStudentById(id);

        studentCount++;
    }

    private void displayAll() throws IllegalAccessException {
        TableDisplay.displayHeader(Student.class.getDeclaredFields());

        for (int i = 0; i < studentCount; i++) {
            TableDisplay.displayCell(students[i]);
        }
    }

    private Student findStudentByID(String id) {
        Map<String, String> mapValue = new HashMap<>();
        mapValue.put("content", "Student");

        for (int i = 0; i < studentCount; i++) {
            if (students[i].id.equals(id))
                return students[i];
        }

        throw new RuntimeException(ErrorMessage.CONTENT_NOT_FOUND.getMessage(mapValue));
    }

    private void updateStudentByID(String id) {
        Map<String, String> mapValue = new HashMap<>();
        mapValue.put("content", "Student");

        for (int i = 0; i < studentCount; i++) {
            if (students[i].id.equals(id)) {
                students[i] = setStudentById(id);
                System.out.println("\nStudent has been updated!");
                return;
            }
        }

        throw new RuntimeException(ErrorMessage.CONTENT_NOT_FOUND.getMessage(mapValue));
    }

    private Student setStudentById(String id) {
        Student student = new Student();

        student.setId(id);
        student.setName(InputHelper.inputString("Enter student name: "));
        student.setAge(InputHelper.inputInt("Enter student age (age >= 18): "));
        student.setAddress(InputHelper.inputString("Enter student address: "));
        student.setGender(InputHelper.inputString("Enter student gender (male or female): "));
        student.setEmail(InputHelper.inputString("Enter student email: "));

        return student;
    }
}