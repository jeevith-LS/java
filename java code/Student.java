 import java.util.*;
class Ab{
    int y,z;
    String x;
    Ab(String x,int y,int z){
      this.x=x;
      this.y=y;
      this.z=z;
    }
      void getdeteails(){
      System.out.print(x+" "+y+" "+z);
      }   
} 
public class Student {
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String x=sc.next();
    int y=sc.nextInt();
    int z =sc.nextInt();
     Ab obj = new Ab(x,y,z);
     obj.getdeteails();
  }  
}
