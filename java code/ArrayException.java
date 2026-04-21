import java.util.*;
public class ArrayException {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         int n=5;
        int[] arr=new int[n];
        try {
            System.out.println(arr[15]);
        } catch ( Exception e) {
            System.out.println("no length"+ " "+n);
        }
        finally{
            System.out.println("...end...");
        }
    }}

