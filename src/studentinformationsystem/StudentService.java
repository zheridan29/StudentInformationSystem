/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinformationsystem;

import java.util.ArrayList;

/**
 *
 * @author Ace Z Gutierrez
 */
public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for(Student s : students) {
            System.out.println(
                    "ID: " + s.getId()
                    + " | Name: " + s.getName()
                    + " | Course: " + s.getCourse()
                    + " | Age: " + s.getAge()
            );
        }
    }

    public Student findStudent(int id) {

        for(Student s : students) {
            if(s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    public boolean updateStudent(
            int id,
            String name,
            String course,
            int age) {

        Student s = findStudent(id);

        if(s == null)
            return false;

        s.setName(name);
        s.setCourse(course);
        s.setAge(age);

        return true;
    }

    public boolean deleteStudent(int id) {

        Student s = findStudent(id);

        if(s == null)
            return false;

        students.remove(s);
        return true;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}
