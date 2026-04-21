import java.util.*;
public class leapyear1 {
    public static void main(String[] args) {
      int year;
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter a year: ");
       year=sc.nextInt();
       if((year%4==0 && year%100!=0) ||( year%400==0)){
          System.out.print("leap year");
       }
       else{
        System.out.print("not a leap year");
       }
    }
}

