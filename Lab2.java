public class Lab2 {
    public static int linearSearch(int []arr,int element,int size){
        if(size==0) return -1;
        if((arr[size-1])==element) return (size-1);
        return linearSearch(arr, element, size-1);
    }
     
 public static void main(String[] args) { 
     
  int arr[] = {10,20,30,40,50,60,70}; 
  int element = 50; 
  int size=arr.length; 
   
  int result = linearSearch(arr,element,size); 
  System.out.println(result); 
 }
}
