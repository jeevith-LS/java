import java.util.*;
public class Secondlargest1 {
    public static void main(String[] args){
        Scanner sc  =new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
             arr[i] =sc.nextInt();
            
        }
        int lar1=0;
        for (int i = 0; i < arr.length; i++) {
             if(lar1<arr[i]){
              lar1=arr[i];
             }
            
        }
        int lar2=0;
        for(int i=0;i<n;i++){
            if(lar2<arr[i] && arr[i]<lar1){
                lar2=arr[i];
            }
        }
        System.out.print(lar2);
    }
}

