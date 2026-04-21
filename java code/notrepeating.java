import java.lang.*;
import java.util.*;
public class notrepeating {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        char arr[]=str.toCharArray();
        for(int i=0;i<arr.length;i++){
        int count=1;
         for(int j=0;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                count++;
                   
            }
          }

        }

    }
}
