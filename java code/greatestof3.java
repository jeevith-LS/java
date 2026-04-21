import java.util.*;
public class greatestof3 {
    public static void main(String[] args){
        int a,b,c;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter 3 numbers");
        a=sc. nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>b && a>c)
        {
            System.out.print("a is greatest");
        }
        else if(b>a && b>c){
            System.out.print("b is greatest");
        }
        else if(c>a && c>b){
            System.out.print("c is greatest");
        }
else{
    System.out.print(" all are equal");
}
    }
    
}
