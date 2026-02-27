package ExceptionHandling;

import java.lang.reflect.Array;

public class E1 {
    public static void main(String[] args) {
        int i, j, k = 0;
        i = 0;
        j = 0;
        try {
            k = i / j;
            int[] arr = {1, 2, 3, 4, 5};
            System.out.println(arr[10]);

        } catch (ArithmeticException e) {
            System.out.println("Undeined ");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Index");
        } catch (Exception e) {
            System.out.println("Unkown Excpetion Occured");
        } finally {
            System.out.println("this will get executed no matter what");
        }
        System.out.println("Hello");
    }

    static {
        System.out.println("Execution starts");
    }
}

