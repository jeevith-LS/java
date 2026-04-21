import java.util.*;
public class Findmiddle {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int size=sc.nextInt();
    int[] arr=new int[size];
    for(int i=0;i<=(size-1);i++){
        arr[i]=sc.nextInt();  
    }
    int low=1;
    int high=size;
    int mid =(low+high)/2;
    System.out.print(mid);
}
}
