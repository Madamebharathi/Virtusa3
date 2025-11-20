package com.virtusa;

import com.virtusa.bal.EmployBal;
import com.virtusa.exception.EmployException;
import com.virtusa.model.Employ;
import com.virtusa.model.Gender;

import java.util.List;
import java.util.Scanner;

public class EmployMain {

    static EmployBal employBal = new EmployBal();

    public static void addEmploy() throws EmployException {
        Scanner sc = new Scanner(System.in);
        Employ employ = new Employ();

        System.out.println("Enter Emp No: ");
        employ.setEmpno(sc.nextInt());
        System.out.println("Enter Name: ");
        employ.setName(sc.next());
        System.out.println("Enter Gender (MALE/FEMALE): ");
        employ.setGender(Gender.valueOf(sc.next()));
        System.out.println("Enter Department: ");
        employ.setDept(sc.next());
        System.out.println("Enter Designation: ");
        employ.setDesig(sc.next());
        System.out.println("Enter Salary: ");
        employ.setBasic(sc.nextDouble());

        System.out.println(employBal.addEmployBal(employ));
    }

    public static void showEmploy() {
        List<Employ> employList = employBal.showEmployBal();
        employList.forEach(System.out::println);
    }

    public static void searchEmploy() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Emp No: ");
        int empno = sc.nextInt();

        Employ employ = employBal.searchEmployBal(empno);
        System.out.println(employ != null ? employ : "Employ Not Found");
    }

    public static void deleteEmploy() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Emp No: ");
        int empno = sc.nextInt();

        System.out.println(employBal.deleteEmployBal(empno));
    }

    public static void updateEmploy() throws EmployException {
        Scanner sc = new Scanner(System.in);
        Employ employ = new Employ();

        System.out.println("Enter Emp No: ");
        employ.setEmpno(sc.nextInt());
        System.out.println("Enter Name: ");
        employ.setName(sc.next());
        System.out.println("Enter Gender (MALE/FEMALE): ");
        employ.setGender(Gender.valueOf(sc.next()));
        System.out.println("Enter Department: ");
        employ.setDept(sc.next());
        System.out.println("Enter Designation: ");
        employ.setDesig(sc.next());
        System.out.println("Enter Salary: ");
        employ.setBasic(sc.nextDouble());

        System.out.println(employBal.updateEmployBal(employ));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- E M P L O Y   O P T I O N S ---");
            System.out.println("1. Add Employ");
            System.out.println("2. Show Employ");
            System.out.println("3. Search Employ");
            System.out.println("4. Delete Employ");
            System.out.println("5. Update Employ");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> addEmploy();
                    case 2 -> showEmploy();
                    case 3 -> searchEmploy();
                    case 4 -> deleteEmploy();
                    case 5 -> updateEmploy();
                    case 6 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice!");
                }
            } catch (EmployException e) {
                System.err.println(e.getMessage());
            }
        } while (choice != 6);
    }
}
