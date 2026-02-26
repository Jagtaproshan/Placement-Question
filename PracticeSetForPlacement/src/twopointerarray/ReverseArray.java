
// Reverse an Array
// Reverse an array in-place using two pointers.


package twopointerarray;

import java.util.Arrays;

public class ReverseArray {
	public static int[] reverseArray(int[] arr) {
		
		int left = 0;
		int right = arr.length-1;
		
		while(left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			left++;
			right--;
		}
		
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50};
		System.out.println(Arrays.toString(reverseArray(arr)));
	}
}
