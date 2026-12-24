package RecursionPartTwo;

public class tile {

    public static int titlingProblem(int n ){ //floor size is 2 X n

        //basecase
        if(n == 0 || n == 1){
            return 1;
        }

        //work 

        return (n-1) + (n-2);
    }
    

    public static void main(String[] args) {
        
    }
}
