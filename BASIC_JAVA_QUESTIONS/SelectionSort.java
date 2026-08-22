import java.util.Arrays;
public class SelectionSort{
public static void main(String[] args){
    int[] arr = {3,0,4,2,-5};
    selection(arr);
    System.out.println(Arrays.toString(arr));
}
static void selection(int[] arr){
    for(int i = 0 ; i < arr.length ; i ++){
    int last=arr.length-i-1;
    int max=getMaxIndex(arr,last);
    swap(arr,last,max);
    }
}
static int getMaxIndex(int[] arr,int last){
    int max = 0 ;
    for(int i = 0 ; i <= last ; i++){
        if(arr[i]>arr[max]){
            max=i;
        }
    }
    return max;
}
static void swap(int[] arr,int last,int max){
    int temp = arr[max];
    arr[max] = arr[last];
    arr[last] = temp;
}
}