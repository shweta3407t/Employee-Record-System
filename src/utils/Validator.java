package utils;

public class Validator {

    public static boolean  isValidId(Integer id) {
        if (id == null  ) {
            System.out.println("---- SHOULD NOT BE NULL ----");
            return   false;
        }



        if (id < 0) {
            System.out.println("---- SHOULD BE POSITIVE ----");
            return   false;
        }



        return   true;
    }

    public static boolean isNumeric(String value) {
         if(  value == null ||  value.isEmpty()){
         return false;
         }


        if(value.matches( "[\\d]")){

            return     true;

        }
        return      false;
    }

}
