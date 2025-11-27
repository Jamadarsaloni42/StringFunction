public class FirstAndLastOccuranceOfCharacterIndex {
     public static void firstOccuranceOfCharacter(String s1,char ch){
      for(int i=0;i<s1.length();i++){
          if(s1.charAt(i)==ch){
            System.out.println(i);
            break;
          }
      }

        
    }

     public static void lastOccuranceOfCharacter(String s1,char ch){
      for(int i=s1.length()-1;i>=0;i--){
          if(s1.charAt(i)==ch){
            System.out.println(i);
            break;
          }
      }

        
    }
     public static void main(String args[]){
        String s1="Saloni Dattatray Jamadar";
      firstOccuranceOfCharacter(s1,'a');
      lastOccuranceOfCharacter(s1, 'a');
    }
}
