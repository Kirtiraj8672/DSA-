package RecursionPartTwo;

public class binarystringproblem {


    public static void printBinaryStrings(int n , int lastPlace , StringBuilder str){
        //basecase

        //kaam
        if(lastPlace == 0){
            //place 0 on chair n 
            printBinaryStrings(n-1, 0, str.append("0"));
        }

    }

    public static void main(String[] args) {
        
    }
    
}
