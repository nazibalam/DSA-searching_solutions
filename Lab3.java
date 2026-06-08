public class Lab3 {
    public static int binarySearch(int arr[], int element){
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==element) return mid;
            if(arr[mid]<element) low = mid = mid+1;
            if(arr[mid]>element) high = mid-1; 
        }
        return -1;
    }
    public static void main(String[] args) { 
  int arr[] = {10,20,30,40,50,60,70}; 
  int element = 70; 
   
  int result = binarySearch(arr,element); 
  System.out.println(result); 
 } 
}
