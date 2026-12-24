package RecursionPartTwo;

public class tile {

    public static int titlingProblem(int n ){ //floor size is 2 X n

        //basecase
        if(n == 0 || n == 1){
            return 1;
        }

        //work 

        //vertical tiles
        int fnm1 = titlingProblem(n-1);

         //Horizontal tiles
        int fnm2 = titlingProblem(n-2);

        int totalWays = fnm1 + fnm2 ;

        return totalWays;

    }
    

    public static void main(String[] args) {

        System.out.println(titlingProblem(3 )+ " ways ");
        System.out.println(titlingProblem(0 )+ " ways ");
        System.out.println(titlingProblem(1 )+ " ways ");
        System.out.println(titlingProblem(10 )+ " ways ");
        System.out.println(titlingProblem(30 )+ " ways ");
        
    }
}
