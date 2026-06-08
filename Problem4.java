//Problem-4: Sqrt(num) 
//LetCode - 69 
public class Problem4 { 
 // Time Complixity - O(log n) 
 public static long mySqrt(int num) { 
  if (num < 2) 
   return num; 
 
  long low = 2; 
  long high = num / 2; 
  long result = 0; 
  while (low <= high) { 
   long mid = low + (high - low) / 2; 
   result = mid * mid; 
   if (result == num) { 
    return mid; 
   } else if (result < num) { 
    low = mid + 1; 
   } else if (result > num) { 
    high = mid - 1; 
   } 
  } 
  return high; 
 } 
 public static void main(String[] args) { 
  int num = 36; 
  long result = mySqrt(num); 
  System.out.println(result); 
 } 
} 