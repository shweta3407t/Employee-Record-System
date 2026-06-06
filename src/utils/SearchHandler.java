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
                service.EmployeeService.searchEmp(id, emp);

                break;

            case 2:
                System.out.println("ENTER EMP ID : ");
                Integer name = sc.nextInt();
                sc.nextLine();
                service.EmployeeService.searchEmp(name, emp);

                break;

            case 3:
                System.out.println("ENTER EMP ID : ");
                Integer dep = sc.nextInt();
                sc.nextLine();
                service.EmployeeService.searchEmp(dep, emp);

                break;
            case 4:

                break;
            default:
                System.out.println("INVALIDE OPTION SELECTED ");
                break;
        }
    }
}
