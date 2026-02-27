package ExceptionHandling;

public class E3 {
     static void checkAge(int age){
        if(age >= 18){
            System.out.println( "Elligble = access Granted!");

        }else{
            throw new RuntimeException("Not Elligble = access Denied");

        }
    }
    public static void main(String[] srgs){
         checkAge(25);
    }
}
