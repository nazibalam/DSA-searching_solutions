public class Lab4 {
    public static int binarySearch(int []arr,int element,int low,int high){
        if (low>high) return -1;
        int mid = (low+high)/2;
        if(arr[mid]== element) return mid;
        else if(arr[mid]>element) {
            high = mid-1;
            return binarySearch(arr, element,low, high);

        }
        else if(arr[mid]<element){
            low = mid+1;
            return binarySearch(arr, element, low,high);
        }

        return -1;
    }
     public static void main(String[] args) { 
  int arr[] = {10,20,30,40,50,60,70}; 
  int element = 50; 
  int low = 0;                int high=arr.length-1; 
   
  int result = binarySearch(arr,element,low,high); 
  System.out.println(result); 
 }
}
