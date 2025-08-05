package string;

public class Test {
    public static void main(String[] args) {
        String s1="www.tedu.cn";
        String s2="http://www.tarena.com";
        String name1=getHostName(s1);
        String name2=getHostName(s2);
        System.out.println(name1);
        System.out.println(name2);


    }
    public static String getHostName(String s){
//        int index=s.indexOf(".");
//        int index1=index;
//        index=s.indexOf(".",index+1);
//        int index2=index;
//        String sub=s.substring(index1+1,index2);
//        return sub;
          int start=s.indexOf(".")+1;
          int end=s.indexOf(".",start);
          return s.substring(start,end);
    }
}
