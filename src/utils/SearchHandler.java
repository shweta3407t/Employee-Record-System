package utils;

import java.util.HashMap;
import java.util.Scanner;

public class SearchHandler {

    public static void update(Scanner sc, HashMap<Integer, model.Employee> emp) {
        System.out.println("""
                ENTER 1. SEARCH BY ID
                2. SEARCH BY NAME
                3. SEARCH BY DEPARTMENT
                4. EXIT SEARCH
                """);

        int choose = sc.nextInt();
        sc.nextLine();

        switch (choose) {
            case 1:
                System.out.println("ENTER EMP ID : ");
                Integer id = sc.nextInt();
                sc.nextLine();

                service.EmployeeService. searchById(id, emp);

                break;

            case 2:
                System.out.println("ENTER EMP NAME : ");
                Integer name = sc.nextInt();
                sc.nextLine();
                service.EmployeeService. searchById(name, emp);

                break;

            case 3:
                System.out.println("ENTER EMP DEPARTMENT : ");
                 String dep = sc.next();
                sc.nextLine();
                service.EmployeeService. searchDepartment(dep, emp);

                break;
            case 4:

                break;
            default:
                System.out.println("INVALID OPTION SELECTED ");
                break;
        }
    }
}
