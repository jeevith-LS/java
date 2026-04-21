
public class stringbuffer {
    public static void main(String[] args){
        StringBuffer sb = new StringBuffer("apple apple");
        System.out.println(sb.capacity());
        System.out.println(sb);
        sb.append("apple");
        System.out.println(sb);
        sb.delete(0,6);
        System.out.println(sb);
        sb.insert(0,"D");
        System.out.println(sb);

    }
    
}
