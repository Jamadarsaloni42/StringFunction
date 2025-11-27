public class Count {

    public static void differentCountOfString(String s1,int letter,int digit,int space,int symbol){
      
          for(int i=0;i<s1.length();i++){
              char ch=s1.charAt(i);
              if(ch>='A' && ch<='Z' || ch>='a' && ch<='z'){
                letter++;
              }
              else if(ch>='0' && ch<='9'){
                digit++;

              }
              else if(ch==' '){
                space++;
              }
              else{
                symbol++;
              }
          }
          System.out.println(letter);
          System.out.println(digit);
          System.out.println(space);
          System.out.println(symbol);
       
       
    }
    public static void main(String args[]){
        String s1=" Saloni Dattatray Jamadar 012 @#$ ".trim();
        differentCountOfString(s1, 0, 0, 0, 0);
    }
    
}
