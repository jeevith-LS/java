class re{
    int x;
    int y;
    re(int x,int y){
        this.x = x;
        this.y = y;
    }

    re dec(){
        
      re obj = new re(x,y);
      obj.x = x+2;
      obj.y = y+3;
      return obj;

    }
}

public class Aaa {
    public static void main(String[] args) {
        re a;
        re b = new re(7,10  );
        a = b.dec();
        System.out.println(b.x);
        System.out.println(a.x);
        System.out.println(a.y);
    }
}
