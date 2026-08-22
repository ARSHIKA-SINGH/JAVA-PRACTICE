import java.util.Arrays;
public class bubble_sort{
    public static void main(String[] args){
        int[] arr = {-1,7,-32,0,89};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void bubble(int[]arr){
        boolean swapped;
        //for each step , max item will come at last respective index
        for(int i = 0 ; i< arr.length ; i ++){
            swapped = false ; 
            for(int j = 0 ; j < arr.length - 1; j ++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                    swapped = true;
                }
            }
            //if you did not swap for a particular value of i , it means that the array is sorted hence stop 
            if(!swapped){    // or if(swapped == false)
                break;
            }
        }
    }
}