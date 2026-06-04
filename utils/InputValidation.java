package utils;

 
public class InputValidation {
    public static boolean isNegative(Integer id) {
        if (id < 0) {
            System.out.println("----SALARY SHOULD BE POSITIVE ----");
            return false;
        }
        return true;
    }

    // public static boolean isNumaric( String salary){
    // if( salary == null || salary.isEmpty()){
    // return false;
    // }

    // try{
    // Integer.parseInt( salary);
    // return true;
    // }catch(Exception e){
    // return false;
    // }
    // }

}
