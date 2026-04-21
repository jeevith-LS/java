


class cons {
         int a,b;
       cons(int a,int b){
        this.a = a;
        this.b = b;
   }
   void getnum(){
   System.out.print(a + " " + b);
}
}

public class DEFAULT {
   public static void main(String[] args){
    cons integer=new cons(2,3);
    integer.getnum();
   } 
}
