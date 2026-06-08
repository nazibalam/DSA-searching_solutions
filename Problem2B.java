public class Problem2B {
    public static int lastOccurence(int arr[], int element){
        int low = 0;
        int high = arr.length-1;
        while (low<=high){
            int mid = (low+high)/2;
            if(element>arr[mid]){
                low = mid +1;

            }
            else if(element <arr[mid]){
                high = mid-1;

            }
            else if(element == arr[mid]){
                if(mid == high || arr[mid]!=arr[mid+1])
                return mid;
               else {
                low  = mid +1;
            }

            }
         
        }
        return -1;
    }
 
    public static void main(String[] args) { 
  int arr[] = { 10, 20, 20, 30, 30, 30, 50 }; 
  int element = 30; 
  int result = lastOccurence(arr, element); 
  System.out.println(result); 
 }
    
}
