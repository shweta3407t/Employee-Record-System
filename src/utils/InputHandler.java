package utils;

import model.Employee;

import java.util.HashMap;
import java.util.Scanner;

public class InputHandler {
    public static String getEmpName(Scanner sc) {
        System.out.print("ENTER EMP NAME : ");
        String name = sc.nextLine();

        if (Validator.isNumeric(name)) {
            System.out.println("----NAME SHOULD BE STRING ONLY ----");
            return getEmpName(sc);
        }

        return name;
    }

    public static String getEmpDepartment(Scanner sc) {
        System.out.print("ENTER EMP DEPARTMENT : ");
        String dep = sc.nextLine();

        if (Validator.isNumeric(dep)) {
            System.out.println("----DEPARTMENT SHOULD BE STRING ONLY ----");
            return getEmpDepartment(sc);
        }
        return dep;
    }

    public static String getEmpPosition(Scanner sc) {
        // pos
        System.out.print("ENTER EMP POSITION : ");
        String pos = sc.nextLine();

        if (Validator.isNumeric(pos)) {
            System.out.println("----POSITION SHOULD BE STRING ONLY ----");
            return getEmpPosition(sc);
        }
        return pos;
    }

    public static int getEmpSalary(Scanner sc) {
        System.out.print("ENTER EMP SALARY : ");
        int sal = sc.nextInt();


        if (!Validator.isValidId(sal)) {

            return getEmpSalary(sc);
        }
//        try {
//            if (Validator.isValidId(sal)) {
//
//                return getEmpSalary(sc);
//            }
//        } catch (Exception e) {
//            System.out.println("----SALARY SHOULD BE NUMARIC-----");
//
//
//        }


        return sal;
    }


    public static void calculateSalary(Scanner sc, HashMap<Integer, Employee> emp) {

        int totalsalary = 0;
        int sal = getEmpSalary(sc);

        totalsalary += sal;


        System.out.println("TOTAL SALARY EXPENDITURE : " + totalsalary);

    }


}
