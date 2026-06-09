package service;

import model.Employee;
import utils.InputHandler;
import utils.Validator;

import java.util.HashMap;
import java.util.Scanner;

public class EmployeeService {

    public static void addEmp(Scanner sc, HashMap<Integer, model.Employee> emp) {
        boolean isRunning = true;
        while (isRunning) {
            System.out.print("ENTER EMP ID: ");
            int id = sc.nextInt();
            sc.nextLine();


            try {
                if (!Validator.isValidId(id)) {
                    continue;
                }

                if (emp.containsKey(id)) {
                    System.out.println("----EMPLOYEE ALREADY EXIST-----");
                    isRunning = false;
                    continue;
                }
            } catch (Exception e) {
                System.out.println("----ID SHOULD BE NUMERIC----");
            }

            String name = InputHandler.getEmpName(sc);
            String dep = InputHandler.getEmpDepartment(sc);
            String pos = InputHandler.getEmpPosition(sc);
            int sal = InputHandler.getEmpSalary(sc);

            model.Employee employee = new model.Employee(name, dep, pos, sal);
            emp.put(id, employee);

            System.out.println("----- EMPLOYEE ADDED -----");
            isRunning = false;
        }
    }

    public static void viewEmp(HashMap<Integer, model.Employee> emp) {

        if (emp != null && emp.isEmpty()) {
            System.out.println("---NO EMPLOYEE ADDED----");
        } else {
            System.out.println("------ALL EMPLOYEES LIST-----");
            emp.forEach((key, Employee) -> {

                System.out.println("EMP ID : " + key);
                System.out.println("NAME :" + Employee.getName());
                System.out.println("DEPARTMENT : " + Employee.getDepartment());
                System.out.println("POSITION : " + Employee.getPosition());
                System.out.println("SALARY : " + Employee.getSalary());
                System.out.println("---------------------------");

            });
        }

    }


    public static void updateEmp(Scanner sc, Integer id, HashMap<Integer, model.Employee> emp) {

        System.out.println("""
                WHAT YOU WANT TO UPDATE ?
                1.NAME   2.DEPARTMENT   3.POSITION   4.SALARY 5.EXIT UPDATE
                """);
        System.out.print("ENTER CHOICE : ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("ENTER UPDATED NAME : ");
                String newName = sc.next();

                sc.nextLine();

                model.Employee value = emp.get(id);
                String oldName = value.getName();

                String updatedName = value.setName(newName);

                System.out.println("---NAME UPDATED ---" );

                break;
            case 2:
                System.out.print("ENTER UPDATED DEPARTMENT  : ");
                String newDep = sc.next();

                value = emp.get(id);
                String oldDep = value.getDepartment();

                String updateDep = value.setDepartment(newDep);

                System.out.println("----DEPARTMENT UPDATED -----" );

                break;

            case 3:
                System.out.print("ENTER UPDATED POSITION : ");
                String newEmpPos = sc.next();

                value = emp.get(id);
                String oldPos = value.getName();

                String updatePos = value.setPosition(newEmpPos);

                System.out.println("----DEPARTMENT UPDATED -----"  );
                break;

            case 4:
                System.out.print("ENTER UPDATED SALARY : ");
                int newEmpSalary = sc.nextInt();

                sc.nextLine();

                value = emp.get(id);
                int oldSalary = value.getSalary();
                int updateSal = value.setSalary(newEmpSalary);


                System.out.print("---- SALARY UPDATED -----" );

                break;

            case 5:
                break;
            default:
                System.out.println("---INVALID OPTION SELECTED---");
                break;
        }

    }

    public static void deleteEmp(Integer id, HashMap<Integer, model.Employee> emp) {
        if (emp.containsKey(id)) {
            emp.remove(id);
            System.out.println("----EMPLOYEE ID " + id + "REMOVED-----");
        } else
            System.out.println("----EMPLOYEE DOES NOT EXIST----");
    }


    public static void searchById(Integer id, HashMap<Integer, model.Employee> emp) {
        if (emp.containsKey(id)) {
            model.Employee value = emp.get(id);

            System.out.println(value);


            System.out.println("----------------------------------------");

            System.out.println("EMP ID : " + id);
            System.out.println("NAME :" + value.getName());
            System.out.println("DEPARTMENT : " + value.getDepartment());
            System.out.println("POSITION : " + value.getPosition());
            System.out.println("SALARY : " + value.getSalary());
            System.out.println("----------------------------------------");

        } else
            System.out.println("----EMPLOYEE DOES NOT EXIST----");
    }


    // search by name
    public static void searchByName(String name, HashMap<Integer, model.Employee> emp) {

        for(Employee employee : emp.values()){
            if( employee.getName().equalsIgnoreCase(name)){



                System.out.println("----------------------------------------");
                System.out.println("NAME :" +  employee.getName());
                System.out.println("DEPARTMENT : " +  employee.getDepartment());
                System.out.println("POSITION : " +  employee.getPosition());
                System.out.println("SALARY : " +  employee.getSalary());

                System.out.println("----------------------------------------");


            }
        }

    }




//
//    // search by department
public static void searchDepartment(String  dep, HashMap<Integer, model.Employee> emp) {

    for(Employee employee : emp.values()){
        if( employee. getDepartment().equalsIgnoreCase( dep)){



            System.out.println("----------------------------------------");
            System.out.println("NAME :" +  employee.getName());
            System.out.println("DEPARTMENT : " +  employee.getDepartment());
            System.out.println("POSITION : " +  employee.getPosition());
            System.out.println("SALARY : " +  employee.getSalary());


        }
    }

}}
