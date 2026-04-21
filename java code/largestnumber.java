import java.util.*;
public class largestnumber {
    public static void main(String[] args){
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number for a and b: ");
        a= sc.nextInt();
        b=sc.nextInt();
        if(a>b){
            System.out.print("a is largest");
        }
        else if (a==b) {
            System.out.print("a and b are equal");
        }
        else{
            System.out.print("b is largest");
        }
    }
    
}
