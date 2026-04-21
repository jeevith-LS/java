import java.util.Scanner;

public class Ducknumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String num = sc.next();

        if (num.charAt(0) != '0' && num.contains("0")){
            System.out.println("Duck Number");
        }
        else{
            System.out.println("Not a Duck Number");
        }
        sc.close();
    }
}