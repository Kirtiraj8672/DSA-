package RecursionPartTwo;

public class friendsProblem {

    public static int friendsParing(int n){
        //basecase 
        if(n == 1 || n == 2){
            return n;
        }

        //kaam 
        int totalways = friendsParing(n-1) + (n-1)*friendsParing(n-2);

        //callback
        return totalways;
    }


    public static void main(String[] args) {

        System.out.println(friendsParing(3));
        

    }
    
}
