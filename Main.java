import java.util.HashMap;
import java.util.Scanner;

import model.Employee;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("""
                        ENTER :
                        1. ADD EMPLOYEE
                        2. VIEW EMPLOYEE
                        3. UPDATE EMPLOYEE
                        4. DELETE EMPLOYEE
                        5. SEARCH EMPLOYEE
                        6. TOTAL SALARY
                        7. EXIT
                        """);
                System.out.print("ENTER CHOICE : ");
                Integer choice = sc.nextInt();

                HashMap<Integer, Employee> emp = new HashMap<>();

                switch (choice) {
                    case 1:
                        service.EmployeeService.addEmp(sc, emp);

                        break;
                    case 2:
                        service.EmployeeService.viewEmp(emp);

                        break;
                    case 3:
                        System.out.println("ENTER EMP ID TO UPDATE : ");
                        Integer empId = sc.nextInt();
                        sc.nextLine();

                        if (emp.containsKey(empId)) {
                            service.EmployeeService.updateEmp(sc, empId, emp);
                        } else
                            System.out.println("----" + empId + "ID DOES NOT EXIST---");

                        break;
                    case 4:
                        System.out.println("ENTER EMP ID TO DELETE : ");
                        Integer DeleteEmpId = sc.nextInt();
                        sc.nextLine();
                        service.EmployeeService.deleteEmp(DeleteEmpId, emp);
                        break;
                    case 5:
                        System.out.println("""
                                ENTER 1. SEARCH BY ID
                                2. SEARCH BY NAME
                                3. SEARCH BY DEPARTMENT
                                4. EXIT SEARCH
                                """);

                        Integer choose = sc.nextInt();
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
                        break;
                    case 6:
                        service.EmployeeService.empSalary(emp);
                        break;
                    case 7:
                        System.out.println("<<<<<<<EXITING PROGRAM>>>>>");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("INVALIDE OPTION SELECTED");

                        continue;

                }

            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e + "EXCEPTION HANDLED ");
        }
    }

}
