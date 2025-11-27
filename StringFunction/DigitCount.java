public class DigitCount {
    public static int digitCountOfString(String s1,int count){
      for(int i=0;i<s1.length();i++){
          for(int j=48;j<=57;j++){
            if(s1.charAt(i)==j){
              count++;
            }
          }
      }

        return count;
    }
     public static void main(String args[]){
        String s1=" Saloni Dattatray Jamadar 123";
        System.out.println(digitCountOfString(s1,0));
    }
}
