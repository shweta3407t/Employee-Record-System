package service;

import java.util.HashMap;
import java.util.Scanner;

import model.Employee;

public class EmployeeService {

    static Integer salary;
    static int totalsalary = 0;

    public static void empSalary(HashMap<Integer, Employee> emp) {

        System.out.println("TOTAL SALARY EXPENDITURE : " + totalsalary);

    }

    public static void addEmp(Scanner sc, HashMap<Integer, Employee> emp) {
        boolean isRunning = true;
        while (isRunning) {
            System.out.print("ENTER EMP ID : ");
            Integer id = sc.nextInt();
            sc.nextLine();

            // validate
            boolean isValide = utils.InputValidation.isNegative(id);

            if (!isValide) {

                continue;

            }

            // check exist or not
            if (emp.containsKey(id)) {
                System.out.println("----EMPLOYEE ALREADY EXIST-----");
                isRunning = false;
            }

            System.out.print("ENTER EMP NEME : ");
            String name = sc.next();
            sc.nextLine();

            System.out.print("ENTER EMP DEPERTMENT : ");
            String dep = sc.nextLine();

            System.out.print("ENTER EMP POSITION : ");
            String pos = sc.nextLine();

            while (true) {
                System.out.print("ENTER EMP SALARY : ");
                salary = sc.nextInt();
                sc.nextLine();
                // validate
                boolean isValideSalary = utils.InputValidation.isNegative(salary);
                if (!isValideSalary) {



                }



                //TODO : iska input number hi validate karna hai

                // // isvalide numeric   

                // boolean isNumaricSalary = utils.InputValidation.isNumaric(salary);
                // if (!isNumaricSalary) {
                //     continue;
                // }

                totalsalary += salary;
                model.Employee newEmployee = new Employee(name, dep, pos, salary);
                emp.put(id, newEmployee);
                System.out.println("----EMPLOYEE ADDED SUCESSFULLY----");

            }

        }

    }

    public static void viewEmp(HashMap<Integer, Employee> emp) {

        if (emp.isEmpty()) {
            System.out.println("---NO EMPLOYEE ADDED----");
        } else if (emp != null) {
            emp.forEach((key, Employee) -> {
                System.out.println("EMP ID : " + key);
                System.out.println("NAME :" + Employee.empName());
                System.out.println("DEPARTMENT : " + Employee.empDepartment());
                System.out.println("POSITION : " + Employee.empPosition());
                System.out.println("SALARY : " + Employee.empSalary());
                System.out.println("--------------------------");

            });

        }
    }

    public static void updateEmp(Scanner sc, Integer id, HashMap<Integer, Employee> emp) {

        System.out.println("""
                WHAT YOU WANT TO UPDATE ?
                1.NAME   2.DEPARTMENET   3.POSITION   4.SALARY 5.EXIT UPDATE
                """);
        Integer choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                System.out.println("ENTER UPDATED NAME : ");
                String newName = sc.next();

                sc.nextLine();

                Employee value = emp.get(id);
                String oldName = value.empName();

                String updatedName = value.empName().replaceAll(oldName, newName);

                System.out.println("---NAME UPDATED ---" + updatedName);

                break;
            case 2:
                System.out.println("ENTER UPDATED DEPARTMENT  : ");
                String newEmpDep = sc.next();
                sc.nextLine();

                value = emp.get(id);
                String oldDep = value.empDepartment();
                String newDep = value.empDepartment().replaceAll(oldDep, newEmpDep);

                System.out.println("----DEPARTMENT UPDATED -----" + newDep);

                break;

            case 3:
                System.out.println("ENTER UPDATED POSITION : ");
                String newEmpPos = sc.next();
                sc.nextLine();

                value = emp.get(id);
                String oldPos = value.empPosition();
                String newPos = value.empPosition().replaceAll(oldPos, newEmpPos);

                System.out.println("----DEPARTMENT UPDATED -----" + newPos);
                break;

            // case 4:
            // System.out.println("ENTER UPDATED SALARY : ");
            // Integer newEmpSalary = sc.nextInt();
            // sc.next();
            // sc.nextLine();

            // value = emp.get(id);
            // Integer oldSalary = value.empSalary();
            // Integer newSalary = value.empSalary().replaceAll(oldSalary, newEmpSalary);

            // System.out.println("---- SALARY UPDATED -----" + newSalary);

            // break;

            case 5:
                break;
            default:
                System.out.println("---INVALIDE OPTION SELECTED---");
                break;
        }

    }

    public static void deleteEmp(Integer id, HashMap<Integer, Employee> emp) {
        if (emp.containsKey(id)) {
            emp.remove(id);
            System.out.println("----EMPLOYEE ID " + id + "REMOVED-----");
        } else
            System.out.println("----EMPLOYEE DOES NOT EXIST----");
    }

    // search by id
    public static void searchEmp(Integer id, HashMap<Integer, Employee> emp) {
        if (emp.containsKey(id)) {
            Employee value = emp.get(id);

            System.out.println(value);

            System.out.println("EMP ID : " + id);
            System.out.println("NAME :" + value.empName());
            System.out.println("DEPARTMENT : " + value.empDepartment());
            System.out.println("POSITION : " + value.empPosition());
            System.out.println("SALARY : " + value.empSalary());
        } else
            System.out.println("----EMPLOYEE DOES NOT EXIST----");
    }

    // search by name
    public static void searchEmp(String name, HashMap<Integer, Employee> emp) {

    }

    // search by department
    public static void searchEmpDep(String dep, HashMap<Integer, Employee> emp) {

    }

}
