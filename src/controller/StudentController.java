package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.FeeCalculable;
import model.InvalidStudentException;
import model.PostgraduateStudent;
import model.Student;
import model.UndergraduateStudent;

public class StudentController {

    private final List<Student> students;

    public StudentController() {
        this.students = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void addStudent(String type, String id, String name, String baseFeeText, String detailText)
            throws InvalidStudentException {

        if (id == null || id.trim().isEmpty()) {
            throw new InvalidStudentException("Student ID cannot be empty.");
        }

        String trimmedId = id.trim();
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(trimmedId)) {
                throw new InvalidStudentException("Duplicate Student ID: " + trimmedId);
            }
        }

        double baseFee = parseDouble(baseFeeText, "Base fee must be a valid number.");

        if (type == null) {
            throw new InvalidStudentException("Student type is required.");
        }

        Student newStudent;
        if ("Undergraduate".equalsIgnoreCase(type.trim())) {
            int credits = parseInt(detailText, "Credits must be a valid integer.");
            newStudent = new UndergraduateStudent(trimmedId, name, baseFee, credits);
        } else if ("Postgraduate".equalsIgnoreCase(type.trim())) {
            double researchFee = parseDouble(detailText, "Research fee must be a valid number.");
            newStudent = new PostgraduateStudent(trimmedId, name, baseFee, researchFee);
        } else {
            throw new InvalidStudentException("Invalid student type: " + type);
        }

        students.add(newStudent);
    }

    public void updateStudent(String id, String name, String baseFeeText, String detailText)
            throws InvalidStudentException {

        Student existing = findStudentById(id);

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidStudentException("Student name cannot be empty.");
        }

        double baseFee = parseDouble(baseFeeText, "Base fee must be a valid number.");
        if (baseFee <= 0) {
            throw new InvalidStudentException("Base fee must be greater than zero.");
        }

        Student updatedStudent;
        if (existing instanceof UndergraduateStudent) {
            int credits = parseInt(detailText, "Credits must be a valid integer.");
            updatedStudent = new UndergraduateStudent(existing.getStudentId(), name.trim(), baseFee, credits);
        } else if (existing instanceof PostgraduateStudent) {
            double researchFee = parseDouble(detailText, "Research fee must be a valid number.");
            updatedStudent = new PostgraduateStudent(existing.getStudentId(), name.trim(), baseFee, researchFee);
        } else {
            throw new InvalidStudentException("Unknown student subtype.");
        }

        int index = students.indexOf(existing);
        students.set(index, updatedStudent);
    }

    public void deleteStudent(String studentId) throws InvalidStudentException {
        Student student = findStudentById(studentId);
        students.remove(student);
    }

    public double getStudentTotalFee(String studentId) throws InvalidStudentException {
        Student student = findStudentById(studentId);
        if (student instanceof FeeCalculable) {
            return ((FeeCalculable) student).calculateTotalFee();
        }
        throw new InvalidStudentException("Student does not support fee calculation.");
    }

    public Student findStudentById(String studentId) throws InvalidStudentException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new InvalidStudentException("Please select or enter a valid Student ID.");
        }

        String trimmedId = studentId.trim();
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(trimmedId)) {
                return s;
            }
        }

        throw new InvalidStudentException("Student not found with ID: " + trimmedId);
    }

    private int parseInt(String text, String errorMessage) throws InvalidStudentException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidStudentException(errorMessage);
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidStudentException(errorMessage);
        }
    }

    private double parseDouble(String text, String errorMessage) throws InvalidStudentException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidStudentException(errorMessage);
        }
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidStudentException(errorMessage);
        }
    }
}
