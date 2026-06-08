//Problem-6: . Search in Rotated Sorted Array 
//LetCode – 33 
 
public class Problem6 { 
 
 // Time Complixity - O(log n) 
 public static int search(int[] arr, int element) { 
 
  int low = 0; 
  int high = arr.length - 1; 
 
  while (low <= high) { 
 
   int mid = (low + high) / 2; 
 
   // 1. Mid is Matching 
   if (element == arr[mid]) { 
    return mid; 
   } 
 
   // 2. Mid's left Subarray Sorted 
   if (arr[mid] >= arr[low]) { 
    if (element >= arr[low] && element <= arr[mid]) { 
     high = mid - 1; 
    } else { 
     low = mid + 1; 
    } 
    // 3. Mid's right Subarray is Sorted 
   } else { 
    if (element >= arr[mid] && element <= arr[high]) { 
     low = mid + 1; 
    } else { 
     high = mid - 1; 
    } 
   } 
  } 
  return -1; 
 } 
 
 public static void main(String[] args) { 
 // int arr[] = { 30, 40, 50, 60, 70, 10, 20 }; 
  int arr[] = { 60,70,10, 20, 30, 40, 50 }; 
  int element = 60; 
  int result = search(arr, element); 
  System.out.println(result); 
 } 
} 