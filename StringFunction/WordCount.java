public class WordCount {
    public static int wordCountOfString(String s1,int count){
       
        for(int i=0;i<s1.length();i++){
         if(s1.charAt(i)==' ' && s1.charAt(i+1)!=' ' ){
            count++;
            
         }
        }   
        
        if(!s1.isEmpty()){
             count=count+1;
        }
       
        return count;

    }

     public static void main(String args[]){
        String s1="saloni dattatray jamadar ".trim();
        System.out.println(wordCountOfString(s1,0));
    }
}
