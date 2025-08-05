package string;

public class trimDemo {
    public static void main(String[] args) {
        String str="    hello   ";
        System.out.println(str);
        System.out.println(str.length());
        String trim=str.trim();
        System.out.println(trim);
        System.out.println(trim.length());
    }
}
