import java.util.*;
public class CHARat {
    public  static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     System.out.print("enter search word: ");
     String str=sc.nextLine();
     System.out.print("enter search element: ");
     int a=sc.nextInt();
     
     System.out.println(str.charAt(a));
    }
}
