import java.util.*;
public class secondlargest {
    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
int arr[]=new int[a];
for(int i=1;i<=a;i++){
    arr[i]=sc.nextInt();
}
int largest=0;
for(int i=0;i<=a;i++){
    if(arr[largest]<arr[i]){
        largest = i;
    }
}
int second = 0;
for(int i = 0;i<a;i++){
    if(arr[largest]<arr[second] && arr[i]>arr[second]){
        second = i;
    }
}
System.out.println(arr[second]);
    }
}
