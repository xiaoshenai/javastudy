package string;

public class charAtDemo {
    public static void main(String[] args) {
        String Str="www.tedu.cn";
        char c=Str.charAt(4);
        System.out.println(c);
        for(int i=0;i<Str.length();i++){
            c=Str.charAt(i);
            System.out.println(c);
        }

        String s="上海自来水自来海上";
//        boolean check=true;
//        for(int i=0;i<s.length()/2;i++){
//            char c1=s.charAt(i);
//            char c2=s.charAt(i);
//            if(c1!=c2){
//                System.out.println("不是回文");
//                check=false;
//                break;
//            }
//        }
//        if(check) {
//            System.out.println("是回文");
//        }
//        for(int i=0;i<s.length()/2;i++){
//            char c1=s.charAt(i);
//            char c2=s.charAt(i);
//            if(c1!=c2){
//                System.out.println("不是回文");
//                return;
//            }
//        }
//        System.out.println("是回文");
        for(int i=0;i<s.length()/2;i++){
            char c1=s.charAt(i);
            char c2=s.charAt(s.length()-1-i);
            if(c1!=c2){
                System.out.print("不");
                break;
            }
        }
        System.out.println("是回文");
    }
}
