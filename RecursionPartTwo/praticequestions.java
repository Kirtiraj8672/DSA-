package RecursionPartTwo;

public class praticequestions {
    
        //question 1 
        public static void findOcc(int key , int index , int[] arr){
            //basecase 
            if(arr[index] == arr.length-1){
                return ;
            }
            //kaam 
            if(arr[index] == key){
                System.out.print(index);
            }
            //callback
            findOcc(key, index+1, arr);

        }


    public static void main(String[] args) {
        
        //question 1 
        int[] arr = {3,2,4,5,6,2,7,2,2};
        findOcc(2, 0, arr);

    }
}
