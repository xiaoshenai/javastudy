package string;

public class StringDemo {
    public static void main(String[] args) {
        String s1="123abc";
        String s2="123abc";
        System.out.println("s1:"+s1);
        System.out.println("s2:"+s2);
        System.out.println(s1==s2);
        String s3=new String("123abc");
        System.out.println("s3:"+s3);
        System.out.println(s3==s1);
        s1=s1+"!";
        System.out.println("s1:"+s1);
        System.out.println("s2:"+s2);
        System.out.println(s1==s2);
        String s4="123"+"abc";//出发了预计算特性
        System.out.println("s4:"+s4);
        System.out.println(s4==s2);
        String s="123";
        String s5=s+"abc";
        System.out.println("s5:"+s5);
        System.out.println(s5==s2);

    }
}
