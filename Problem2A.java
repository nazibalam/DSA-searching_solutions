 
public class Problem2A { 
 public static int lastOccurence(int arr[],int element) { 
  for(int i=arr.length-1;i>=0;i--) { 
   if(element == arr[i]){ 
    return i; 
   } 
  } 
 return -1; 
 } 
 public static void main(String[] args) { 
  int arr[] = {10,20,20,30,30,30,50}; 
  int element = 30; 
  int result = lastOccurence(arr,element); 
  System.out.println(result); 
 } 
}