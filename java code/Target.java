import java.util.*;
public class Target {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int[] arr=new int[n];
       for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
       }
       System.out.println("target num");
       int tar=sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if(tar==arr[i]){
                tar=i;
            }  
        }
        int F=0;
        int S=1;
        int index=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<tar && tar<arr[i+1]){
             index=i+1;
             break;

            }
          
        }
        if(tar<arr[0]){
         index = 0;
        }
        else if(tar>arr[n-1]){
            index = n;
        }
        System.out.println(tar+" "+index);
       
    }
} 

    

