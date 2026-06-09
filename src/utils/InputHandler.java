package utils;

import model.Employee;

import java.util.HashMap;
import java.util.Scanner;

public class InputHandler {
    public static String getEmpName(Scanner sc) {
        System.out.print("ENTER EMP NAME : ");
        String name = sc.nextLine();

        if (!Validator. isNumeric(name)) {
            System.out.println("----NAME SHOULD BE STRING ONLY ----");
            return getEmpName(sc);
        }

        return name;
    }

    public static String getEmpDepartment(Scanner sc) {
        System.out.print("ENTER EMP DEPARTMENT : ");
        String dep = sc.nextLine();

        if (!Validator. isNumeric(dep)) {
            System.out.println("----DEPARTMENT SHOULD BE STRING ONLY ----");
              getEmpDepartment(sc);
        }
        return dep;
    }

    public static String getEmpPosition(Scanner sc) {
        // pos
        System.out.print("ENTER EMP POSITION : ");
        String pos = sc.nextLine();
        System.out.println("**********");
        if (!Validator. isNumeric(pos)) {
            System.out.println("&&&&&&&&&&&");
            System.out.println("----POSITION SHOULD BE STRING ONLY ----");
              getEmpPosition(sc);
        }
        return pos;
    }
    static  int sal;
    static  int totalSalary = 0;

    public static int getEmpSalary(Scanner sc) {
        System.out.print("ENTER EMP SALARY : ");
         sal = sc.nextInt();

         totalSalary+=sal;


        if (!Validator.isValidId(sal)) {
            System.out.println("SALARY SHOULD BE NUMERIC");
             getEmpSalary(sc);
        }




        return sal;

    }


    public static void calculateSalary(Scanner sc, HashMap<  Integer, model.Employee> emp) {
        System.out.println("TOTAL SALARY EXPENDITURE : " + totalSalary);

    }


}
