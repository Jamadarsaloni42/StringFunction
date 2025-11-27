public class Reverse {
    public static String reverseString(String s1,String s2){
        for(int i=s1.length()-1;i>=0;i--){
           s2=s2+s1.charAt(i);
        }
        return s2;
    }
    
    public static void main(String args[]){
        String s1=" Saloni Dattatray Jamadar ";
        String s2="";
        System.out.println(reverseString(s1,s2));
    }
}
