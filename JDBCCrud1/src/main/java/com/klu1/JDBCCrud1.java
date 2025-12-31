package com.klu1;

import java.sql.*;
import java.util.Scanner;

public class JDBCCrud1 {

    static String url = "jdbc:mysql://localhost:3306/fsad3";
    static String user = "root";
    static String password = "Abhi@1177";

    public static void main(String[] args) {

        createTables();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Insert Department");
            System.out.println("2. Insert Employee");
            System.out.println("3. View Employees");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> insertdept();
                case 2 -> insertemp();
                case 3 -> viewEmployees();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // ================= TABLE CREATION =================
    static void createTables() {
        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            String deptTable = """
                    CREATE TABLE IF NOT EXISTS dept (
                        dept_id INT PRIMARY KEY,
                        dept_name VARCHAR(50)
                    )
                    """;

            String empTable = """
                    CREATE TABLE IF NOT EXISTS employee (
                        emp_id INT PRIMARY KEY,
                        emp_name VARCHAR(50),
                        salary DOUBLE,
                        dept_id INT,
                        FOREIGN KEY (dept_id) REFERENCES dept(dept_id)
                    )
                    """;

            st.execute(deptTable);
            st.execute(empTable);

            System.out.println("Tables created or already exist.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CREATE DEPARTMENT =================
    static void insertDept() {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            String sql = "INSERT INTO dept VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Dept ID: ");
            ps.setInt(1, sc.nextInt());

            System.out.print("Enter Dept Name: ");
            ps.setString(2, sc.next());

            ps.executeUpdate();
            System.out.println("Department inserted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CREATE EMPLOYEE =================
    static void insertEmployee() {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            String sql = "INSERT INTO employee VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Emp ID: ");
            ps.setInt(1, sc.nextInt());

            System.out.print("Enter Emp Name: ");
            ps.setString(2, sc.next());

            System.out.print("Enter Salary: ");
            ps.setDouble(3, sc.nextDouble());

            System.out.print("Enter Dept ID: ");
            ps.setInt(4, sc.nextInt());

            ps.executeUpdate();
            System.out.println("Employee inserted!");