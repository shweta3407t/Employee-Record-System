import service.EmployeeService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Scanner;

import static java.lang.Class.forName;

class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, model.Employee> emp = new HashMap<>();


//        String url= "jabc:mariyadb;//localhost:3306/jabcdemo";
        try {
             while (  true) {
                System.out.println("""
                        \nENTER :
                        1. ADD EMPLOYEE
                        2. VIEW EMPLOYEE
                        3. SEARCH EMPLOYEE 
                        4. UPDATE EMPLOYEE
                        5. TOTAL SALARY  
                        6. DELETE EMPLOYEE 
                        7. EXIT
                        """);
                System.out.print("ENTER CHOICE : ");

                 String  choice = sc.next();


                switch (choice) {
                    case  "1":
                        EmployeeService.addEmp(sc, emp);
                        break;
                    case  "2":
                        EmployeeService.viewEmp(emp);

                        break;


                    case  "4":
                        System.out.println("ENTER EMP ID TO UPDATE : ");
                        Integer empId = sc.nextInt();
                        sc.nextLine();

                        if (emp.containsKey(empId)) {
                            service.EmployeeService.updateEmp(sc, empId, emp);
                        } else
                            System.out.println("----"  + "ID DOES NOT EXIST---");

                        break;
                    case  "6":
                        System.out.println("ENTER EMP ID TO DELETE : ");
                        Integer DeleteEmpId = sc.nextInt();
                        sc.nextLine();
                        service.EmployeeService.deleteEmp(DeleteEmpId, emp);
                        break;
                    case  "3":
                        utils.SearchHandler.update(sc, emp);
                        break;


                    case  "5":
                         utils.InputHandler.calculateSalary(sc ,emp);
                        break;
                    case  "7":
                        System.out.println("<<<<<<<EXITING PROGRAM>>>>>");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("INVALID OPTION SELECTED");

                      break;



                }


            }

//
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e + "EXCEPTION HANDLED ");
        }
    }
}