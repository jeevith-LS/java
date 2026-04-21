import java.util.*;
public class Arrayinput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int[] arr=new int[5];
       int b=0;

       for(int i=0;i<5;i++){
        arr[i]=sc.nextInt();
         b=b+i;
       }
     for(int i=0;i<5;i++){
        System.out.print(arr[i]+" ");
     }
    }
}
    

