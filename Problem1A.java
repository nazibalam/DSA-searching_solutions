public class Problem1A { 
 
 public static int firstOccurence(int arr[],int element) { 
   
  for(int i=0;i<arr.length;i++) { 
   if(element == arr[i]){ 
    return i; 
   } 
  } 
 
 return -1; 
 } 
 
 public static void main(String[] args) { 
     
  int arr[] = {10,20,20,30,30,30,50}; 
  int element = 20; 
   
  int result = firstOccurence(arr,element); 
  System.out.println(result); 
   
 } 
} 