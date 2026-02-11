package in.rj.manager;

import java.util.ArrayList;
import java.util.HashSet;

import in.rj.frame.Student;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();
    HashSet<String> idSet = new HashSet<>();

    public boolean addStudent(Student student) {
        if (idSet.contains(student.getId())) {
            return false;
        }
        students.add(student);
        idSet.add(student.getId());
        return true;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public boolean idExists(String id) {
        return idSet.contains(id);
    }

    public Student findStudent(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}
