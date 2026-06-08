public class Problem1B { 
 
 public static int firstOccurence(int arr[], int element) { 
 
  int low = 0; 
  int high = arr.length - 1; 
 
  while (low <= high) { 
   int mid = (low + high) / 2; 
 
   if (element > arr[mid]) 
    low = mid + 1; 
   else if (element < arr[mid]) 
    high = mid - 1; 
   else if(element==arr[mid]) { 
    if(mid==0 || arr[mid-1]!=arr[mid]) 
     return mid; 
    else { 
     high= mid-1; 
    } 
   } 
  } 
 
  return -1; 
 } 
 public static void main(String[] args) { 
  int arr[] = { 10, 20, 20, 30, 30, 30, 50 }; 
  int element = 20; 
  int result = firstOccurence(arr, element); 
  System.out.println(result); 
 } 
}