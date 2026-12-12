
package com.student;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();


        // =========================
        // CREATE - ADD STUDENTS
        // =========================

        System.out.println("\n===== ADD STUDENTS =====");

        dao.addStudent(
            "Rahul", 21,
            "rahul@gmail.com", "Java"
        );

        dao.addStudent(
            "Amit", 22,
            "amit@gmail.com", "Python"
        );

        dao.addStudent(
            "Priya", 20,
            "priya@gmail.com", "Full Stack Java"
        );

        dao.addStudent(
            "Sneha", 21,
            "sneha@gmail.com", "Web Development"
        );

        dao.addStudent(
            "Akash", 23,
            "akash@gmail.com", "Java"
        );


        // =========================
        // READ - VIEW ALL STUDENTS
        // =========================

        System.out.println("\n===== VIEW ALL STUDENTS =====");

        dao.viewStudents();


        // =========================
        // READ - SEARCH STUDENT
        // =========================

        System.out.println("\n===== SEARCH STUDENT =====");

        dao.searchStudent(1);


        // =========================
        // UPDATE - UPDATE STUDENT
        // =========================

        System.out.println("\n===== UPDATE STUDENT =====");

        dao.updateStudent(
            1,
            "Rahul Sharma",
            22,
            "rahul123@gmail.com",
            "Python"
        );


        // Display Updated Records

        System.out.println("\n===== UPDATED STUDENTS =====");

        dao.viewStudents();


        // =========================
        // DELETE - DELETE STUDENT
        // =========================

        System.out.println("\n===== DELETE STUDENT =====");

        dao.deleteStudent(2);


        // Display Final Records

        System.out.println("\n===== FINAL STUDENT RECORDS =====");

        dao.viewStudents();

    }
}
