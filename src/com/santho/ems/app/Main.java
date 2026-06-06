package com.santho.ems.app;

import com.santho.ems.dao.EmployeeDAO;
import com.santho.ems.model.Employee;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static EmployeeDAO dao = new EmployeeDAO();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewAll(); break;
                case 3: searchById(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: System.out.println("Exiting..."); System.exit(0);
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addEmployee() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Department: "); String dept = sc.nextLine();
        System.out.print("Salary: "); double salary = Double.parseDouble(sc.nextLine());
        System.out.print("Joining Date (yyyy-mm-dd): "); Date jd = Date.valueOf(sc.nextLine());
        Employee e = new Employee(name, email, dept, salary, jd);
        boolean ok = dao.addEmployee(e);
        System.out.println(ok ? "Employee added." : "Error adding employee.");
    }

    private static void viewAll() {
        List<Employee> list = dao.getAllEmployees();
        System.out.println("\nID | Name | Email | Dept | Salary | Joining Date");
        for (Employee e : list) {
            System.out.printf("%d | %s | %s | %s | %.2f | %s\n",
                e.getId(), e.getName(), e.getEmail(), e.getDepartment(), e.getSalary(), e.getJoiningDate());
        }
    }

    private static void searchById() {
        System.out.print("Enter ID: "); int id = Integer.parseInt(sc.nextLine());
        Employee e = dao.getEmployeeById(id);
        if (e != null) System.out.println("Found: " + e.getName() + " - " + e.getEmail());
        else System.out.println("Not found.");
    }

    private static void updateEmployee() {
        System.out.print("Enter ID to update: "); int id = Integer.parseInt(sc.nextLine());
        Employee existing = dao.getEmployeeById(id);
        if (existing == null) { System.out.println("Employee not found."); return; }
        System.out.print("New Name ("+existing.getName()+"): "); String name = sc.nextLine();
        if (!name.isBlank()) existing.setName(name);
        System.out.print("New Email ("+existing.getEmail()+"): "); String email = sc.nextLine();
        if (!email.isBlank()) existing.setEmail(email);
        System.out.print("New Department ("+existing.getDepartment()+"): "); String dept = sc.nextLine();
        if (!dept.isBlank()) existing.setDepartment(dept);
        System.out.print("New Salary ("+existing.getSalary()+"): "); String sal = sc.nextLine();
        if (!sal.isBlank()) existing.setSalary(Double.parseDouble(sal));
        System.out.print("New Joining Date ("+existing.getJoiningDate()+") yyyy-mm-dd: "); String jd = sc.nextLine();
        if (!jd.isBlank()) existing.setJoiningDate(Date.valueOf(jd));

        boolean ok = dao.updateEmployee(existing);
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    private static void deleteEmployee() {
        System.out.print("Enter ID to delete: "); int id = Integer.parseInt(sc.nextLine());
        boolean ok = dao.deleteEmployee(id);
        System.out.println(ok ? "Deleted." : "Delete failed or not found.");
    }
}
