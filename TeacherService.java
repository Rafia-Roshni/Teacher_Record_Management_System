package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.Teacher;

public class TeacherService {
    private static final String FILE_NAME = "teacher_records.dat";
    private List<Teacher> teacherList;

    public TeacherService() {
        teacherList = loadFromFile();
    }

    // Create / Add Teacher Record
    public boolean addTeacher(Teacher teacher) {
        for (Teacher t : teacherList) {
            if (t.getId() == teacher.getId()) {
                return false; // Duplicate ID
            }
        }
        teacherList.add(teacher);
        saveToFile();
        return true;
    }

    // Read / View All Teacher Records
    public List<Teacher> getAllTeachers() {
        return new ArrayList<>(teacherList);
    }

    // Search Teacher by ID
    public Teacher searchTeacherById(int id) {
        for (Teacher t : teacherList) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    // Update Existing Teacher Record
    public boolean updateTeacher(int id, String newDepartment, String newDesignation, double newSalary) {
        for (Teacher t : teacherList) {
            if (t.getId() == id) {
                t.setDepartment(newDepartment);
                t.setDesignation(newDesignation);
                t.setSalary(newSalary);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    // Delete Teacher Record
    public boolean deleteTeacher(int id) {
        boolean removed = teacherList.removeIf(t -> t.getId() == id);
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    @SuppressWarnings("unchecked")
    private List<Teacher> loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Teacher>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(teacherList);
        } catch (IOException e) {
            System.err.println("Error saving teacher records: " + e.getMessage());
        }
    }
}
