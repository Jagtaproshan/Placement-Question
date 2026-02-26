package twopointerarray;

import java.util.Arrays;

public class ReverseArray2 {
	public static int[] reverseArray2(int[] arr) {
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[left] = temp;
			
			left++;
			right--;
		}
		return arr;
	}
	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50};
		System.out.println(Arrays.toString(reverseArray2(arr)));
	}
}
