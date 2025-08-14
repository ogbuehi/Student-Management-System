package org.management.miva;

import java.util.ArrayList;

public class Student {

    private static long STUDENT_ID = 1001;
    private String name;
    private int grade;
    private String email;
    private static ArrayList<Student> students;

    public Student() {
    }

    public Student(String name, int grade, String email) {
        this.email = email;
        this.name = name;
        this.grade = grade;

    }

    public Student(String name, String email) {
        STUDENT_ID++;
        this.email = email;
        this.name = name;
        students = new ArrayList<>();
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setGrade(int grade) {
        this.grade = grade;
    }

    private void setEmail(String email) {
        this.email = email;
    }

    public static void enrollStudent(String name, String email) {
        Student student = new Student();
        students.add(student);
        System.out.println("CONGRATULATIONS " + name + "!!  YOU HAVE BEEN SUCCESSFULLY ENROLLED WITH ID: " + STUDENT_ID);
    }

    public static void disenrollStudent(int student_id) {
        Student student = students.get(student_id);
        students.remove(student);
        System.out.println(student.name + ", YOU HAVE BEEN SUCCESSFULLY DISENROLLED!");
    }

    public static void updateStudentGrade(int student_id, int grade) {
        Student student = students.get(student_id);
        student.setGrade(grade);
        System.out.println(student.name + "'s GRADE HAS BEEN SUCCESSFULLY UPDATED!");
    }

    public static void editStudentPersonalInfo(int student_id, String name, String email) {
        Student student = students.get(student_id);
        student.setName(name);
        student.setEmail(email);
        System.out.println(student.name + "'s NAME HAS BEEN SUCCESSFULLY CHANGED!");
    }

    public static void viewAllStudents() {
        Student student = new Student();
        students.forEach(student1 -> System.out.println(toString(student)));
    }

    public static void getStudentInfoById(int student_id) {
        Student student = students.get(student_id);
        System.out.println(toString(student));
    }

    public static String toString(Student student) {
        return "Student{" +
                "student_id=" + STUDENT_ID +
                ", name='" + student.name + '\'' +
                ", name='" + student.email + '\'' +
                ", grade=" + student.grade +
                '}';
    }
}
