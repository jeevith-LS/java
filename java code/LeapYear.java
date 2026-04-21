import java.util.*;
public class LeapYear{
    public static void main(String[] arg){
        Scanner sc =new Scanner( System.in);
     System.out.print("enter a year");
     int year=sc.nextInt();
     if((year%4==0 && year%100!=0)||(year%400==0)){
        System.out.println(year+"it is leap year");
     }
     else{
        System.out.println("not leap year");
     }
    } 
}