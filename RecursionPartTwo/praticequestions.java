package RecursionPartTwo;

public class praticequestions {
    
        //question 1 find occurence of number and print index where number is present 
        public static void findOcc(int key , int index , int[] arr){
            //basecase 
            if(index == arr.length){
                return ;
            }
            //kaam 
            if(arr[index] == key){
                System.out.print(index+" ");
            }
            //callback
            findOcc(key, index+1, arr);

        }
        //question 2 convert number into string"

        public static void toString(int num ){

            String [] digitWords = {"zero",
                                    "one",
                                    "two",
                                    "three",
                                    "four",
                                    "five",
                                    "six",
                                    "seven",
                                    "eight",
                                    "nine" };
            //basecase
            if(num == 0){
                return ;
            }
            //kaam
             int digit = num % 10;

            //callback 
            toString(num/10);
            System.out.print(digitWords[digit]+" ");

        }


    public static void main(String[] args) {
        
        //question 1 
        System.out.println("Question 1 :- find occurence of number and print index where number is present");
        int[] arr = {3,2,4,5,6,2,7,2,2};

        findOcc(2, 0, arr);
        System.out.println();

        //question 2 
        System.out.println("Question 2 :- convert number into string");
        int num = 1947;
        toString(num);
        System.out.println();
    }
}
