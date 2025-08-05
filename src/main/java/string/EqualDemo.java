package string;

import java.util.Scanner;

public class EqualDemo {
    public static void main(String[] args) {
        String s1="abc";
        String s2="abc";
        System.out.println(s1==s2);
        String s3=new String("abc");
        System.out.println(s1==s3);
        boolean equal=s1.equals(s3);
        System.out.println(equal);
        Scanner scan=new Scanner(System.in);
        String line=scan.nextLine();
        if(line.toLowerCase().equals("yes")){
            //if(line.equalsIgnoreCase("Yes")){
            System.out.println("答对了");
        }else {
            System.out.println("答错了");
        }
    }
}
