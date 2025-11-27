public class CharacterCount {
    
    public static void characterCountOfString(String s1, String s2){
         for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(s2.indexOf(ch)!=-1){
               continue;
            }
            int count=0;
            for(int j=0;j<s1.length();j++){
                if(s1.charAt(j)==ch){
                    count++;
                }
            }
            s2=s2+ch;
            System.out.println(ch+ ":"+ count);
         }
         
    }

    public static void main(String args[]){
        String s1="Saloni Jamadar";
        String s2=" ";
        characterCountOfString(s1,s2);
    }
}
