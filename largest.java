/*Find the Largest element in an array

Mark as Completed

1944


Problem Statement: Given an array, we have to find the largest element in the array.

Examples

Example 1:
Input: arr[] = {2,5,1,3,0};
Output: 5
Explanation: 5 is the largest element in the array. 

Example2: 
Input: arr[] = {8,10,5,7,9};
Output: 10
Explanation: 10 is the largest element in the array.  */

class largest {
    public static int Largest(int[] arr) {
        // code here
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        
        for(int i=0;i<n;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        
        return max;
    }
}