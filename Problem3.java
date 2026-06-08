//Problem-3: Count the Occurrences of Element in Sorted Array 
//LeetCode -34: Find First and Last Position of Element in Sorted Array 
public class Problem3 { 
 public static int firstOccurrence(int arr[], int element) { 
  int low = 0; 
  int high = arr.length - 1; 
 
  while (low <= high) { 
 
   int mid = (low + high) / 2; 
 
   if (element < arr[mid]) { 
    high = mid - 1; 
   } else if (element > arr[mid]) { 
    low = mid + 1; 
   } else if (element == arr[mid]) { 
    if (mid == 0 || arr[mid - 1] != arr[mid]) { 
     return mid; 
    } else { 
     high = mid - 1; 
    } 
 
   } 
 
  } 
 
  return -1; 
 }
 public static int lastOccurrence(int arr[], int element) { 
 
  int low = 0; 
  int high = arr.length - 1; 
 
  while (low <= high) { 
 
   int mid = (low + high) / 2; 
 
   if (element < arr[mid]) { 
    high = mid - 1; 
   } else if (element > arr[mid]) { 
    low = mid + 1; 
   } else if (element == arr[mid]) { 
    if (mid == arr.length - 1 || arr[mid] != arr[mid + 1]) { 
     return mid; 
    } else { 
     low = mid + 1; 
    } 
 
   } 
  } 
  return -1; 
 } 
  
 // Time Complexity - O(log n) 
 public int[] searchRange(int arr[], int element) { 
  int first = firstOccurrence(arr, element); 
  if (first == -1) 
   return new int[] {-1,-1}; 
 
  int last = lastOccurrence(arr, element); 
  return new int[] {first,last}; 
 } 
 public static int countOccurrences(int arr[], int element) { 
  int first = firstOccurrence(arr, element); 
  if (first == -1) 
   return 0; 
 
  int last = lastOccurrence(arr, element); 
  int count = last - first + 1; 
  return count; 
 } 
 
 public static void main(String[] args) { 
  int arr[] = { 20, 20, 20, 30, 30, 30, 30, 50, 50, 60 }; 
  // int arr[] = { 10, 10, 10, 10, 10, 10 }; 
  int element = 60; 
 
  int resut = countOccurrences(arr, element); 
  System.out.println(resut); 
 } 
} 