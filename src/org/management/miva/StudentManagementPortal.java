package org.management.miva;

import java.util.Scanner;

public class StudentManagementPortal {

    public static void main(String[] args) {

        System.out.println(printWelcomeMessage());

        Scanner scanner = new Scanner(System.in);

        int role = scanner.nextInt();
        switch (role) {
            case 1:
                System.out.println(viewStudentOperations());
                int operation = scanner.nextInt();

                switch (operation) {
                    case 1:
                        System.out.println("Enter your name:");
                        String name = scanner.next();

                        System.out.println("Enter your email:");
                        String email = scanner.next();

                        Student.enrollStudent(name, email);
                        break;

                    case 2:
                        System.out.println("Enter Student ID:");
                        long id = scanner.nextLong();

                        Student.getStudentInfoById((int) id);
                        break;
                    default:
                        System.out.println("Invalid Operation for Students!");
                }
                break;
            case 2:
                System.out.println(viewAdminOperations());

                int number = scanner.nextInt();

                switch (number) {
                    case 1:
                        System.out.println("Enter Student ID: ");
                        long id = scanner.nextLong();

                        System.out.println("Enter Student Name: ");
                        int grade = scanner.nextInt();
                        Student.updateStudentGrade((int)id, grade);
                        break;
                    case 2:
                        System.out.println("Enter Student ID to get Details: ");

                        long stuId = scanner.nextLong();
                        Student.getStudentInfoById((int)stuId);

                        System.out.println("Enter New Name: ");
                        String name = scanner.nextLine();

                        System.out.println("Enter New Email: ");
                        String email = scanner.nextLine();

                        Student.editStudentPersonalInfo((int)stuId, name, email);

                        System.out.println("New Student Details: ");
                        Student.getStudentInfoById((int) stuId);
                        break;
                    case 3:
                        Student.viewAllStudents();
                        break;
                    case 4:
                        System.out.println("Enter Student ID:");
                        long studId = scanner.nextLong();

                        Student.getStudentInfoById((int) studId);
                        break;
                    case 5:
                        System.out.println("Enter Student ID:");
                        long studentId = scanner.nextLong();

                        Student.disenrollStudent((int)studentId);
                        break;
                    default:
                        System.out.println("Invalid Operation for Admins!");



                }
            break;
            default:
                System.out.println("Invalid role");
        }

    }

    public static String printWelcomeMessage() {
        return """
                *****************| WELCOME TO MIVA STUDENT MANAGEMENT PORTAL |******************
                
                Please enter your role to proceed:
                1. Student
                2. Admin
                """;
    }

    public static String viewStudentOperations() {
        return """
                ************| STUDENTS OPERATIONS |**************
                
                1.Enroll
                2.View Transcript
                """;
    }

    public static String viewAdminOperations() {
        return """
                **********| ADMIN OPERATIONS |***********
                
                1.Update Student Grade
                2.Edit Student Personal Info
                3.View All Students
                4.View Student Transcript
                5.Disenroll Student
                """;
    }
}
