package RecursionPartTwo;

public class duplicateStr {


    public static void removeDuplicates(String str , 
        int idx, 
        StringBuilder newStr,
        boolean map[] ){

            //basecase 

            if(idx == str.length()){
                System.out.println(newStr);
                return ;
            }

            //kaam or work 

            char currChar = str.charAt(idx);
            
            if(map[currChar-'a'] == true){
                //duplicate 
                removeDuplicates(str, idx+1, newStr, map);
            }



    } 
    public static void main (String[] args){

    }
    
}
