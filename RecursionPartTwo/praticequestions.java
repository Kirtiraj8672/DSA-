package RecursionPartTwo;

public class praticequestions {
    
        //question 1 
        public static void findOcc(int key , int index , int[] arr){
            //basecase 
            if(arr[index] == arr.length){
                return ;
            }
            //kaam 
            if(arr[index] == key){
                System.out.print(index);
            }

            //callback
            findOcc(key, index, arr);

            
        }


    public static void main(String[] args) {
        
        //question 1 

    }
}
