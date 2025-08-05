package string;

public class SubstringDemo {
    public static void main(String[] args) {
        String str="www.tedu.cn";
        String sub=str.substring(4,8);
        System.out.println(sub);
        sub=str.substring(4);
        System.out.println(sub);
    }
}
