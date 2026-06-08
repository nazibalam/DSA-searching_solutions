class Lab1{
    public static int linearSearch(int arr[], int element){
        for(int i=0;i<arr.length-1;i++){
            if (arr[i]==element) return i;
        }
        return -1;
    }

     public static void main(String[] args) { 
     
  int arr[] = {10,20,30,40,50,60,70}; 
  int element = 50; 
   
  int result = linearSearch(arr,element); 
  System.out.println(result); 
 }
}