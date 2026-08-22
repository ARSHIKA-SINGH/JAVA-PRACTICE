import java.util.Scanner;
public class binary_search{
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr= new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Enter the target element: ");
        int target = sc.nextInt();
        System.out.println(binarySearch(arr,target));
    }
    public static int binarySearch(int[] arr, int target){
        int start = 0 ; 
        int end = arr.length-1;

        if(target>arr[arr.length-1]){
            return -1;
        }

        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]>target){
                end = mid-1;
            }
            else if (arr[mid]<target){
                start = mid+1;
            }
            else if (arr[mid]== target){
                return mid;
            }
        }
        return -1;    
    }
}





