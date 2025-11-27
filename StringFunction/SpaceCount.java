public class SpaceCount {
    
    public static int spaceCountOfString(String s1,int count){
    for(int i=0;i<s1.length();i++){
        if(s1.charAt(i)==' '){
            count++;
        }
    }

        return count;
    }
    public static void main(String args[]){
        String s1=" Saloni Dattatray Jamadar ";
        System.out.println(spaceCountOfString(s1,0));
    }
}
