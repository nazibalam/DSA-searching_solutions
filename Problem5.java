//Problem-5:  Find Peak Element 
//LeetCode - 162 
public class Problem5 { 
 // Time Complixity - O(log n) 
 public static int findPeakElement(int[] arr) { 
 
  int low = 0; 
  int high = arr.length - 1; 
 
  while (low < high) { 
   int mid = (low + high) / 2; 
 
   if (arr[mid] > arr[mid + 1]) { 
    high = mid; 
   } else { 
    low = mid + 1; 
   } 
  } 
  return low; 
 } 
 public static void main(String[] args) { 
 // int arr[] = { 10, 11, 8, 2, 18, 20, 6 }; 
 //        int arr[] = {1,2,3,4,5,6}; 
 //        int arr[] = {6,5,4,3,2,1}; 
  int arr[] = {0,0,0,0,0}; 
  int result = findPeakElement(arr); 
  System.out.println(result); 
 } 
}