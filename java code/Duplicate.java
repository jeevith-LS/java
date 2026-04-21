import java.util.*;
public class Duplicate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
         arr[i]=sc.nextInt();  
        } 
        
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
            if(arr[i]==arr[j+1]){
                
                count++;
            }
        }
     }
    
        for(int i=0;i<count;i++){
            System.out.println(arr[i]+" ");
        }
    }
}


