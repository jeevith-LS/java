import java.util.*;
public class Intersection {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the length of num1");
        int length1=sc.nextInt();
         System.out.println("enter the length of num2");
         int length2=sc.nextInt();

         int[] num1=new int[length1];
         int[] num2=new int[length2];

         for(int i=0;i<num1.length;i++){
            num1[i]=sc.nextInt();
         }

         for(int i=0;i<num1.length;i++){
            num2[i]=sc.nextInt();
         }
         int count = 1;
       
        for(int i=0;i<num1.length;i++){
            for(int j=0;j<num2.length;j++){
                if(num1[i]==num2[j]){
                  count++;
                  break; 
                }
            }
         }
            
         
int[] temp = new int[count-1];
         for(int i=0;i<num1.length;i++){
            for(int j=0;j<num2.length;j++){
                if(num1[i]==num2[j]){
                  temp[i]=num1[i];
                  break;   
                }
            }
         }
         for(int i = 0;i<temp.length;i++){
         System.out.print(temp[i]+" ");
        }
    }
}
