
// Move All Zeros to End
// Move all zeros to the end of the array while maintaining the order of non-zero elements.


package twopointerarray;

import java.util.Arrays;

public class MoveZeros2 {
	public static void moveZeros2(int[] arr) {
		int j = 0;
		
		for(int i = 0; i < arr.length; i++) {
			
			if(arr[i] != 0) {
				arr[j] = arr[i];
				j++;
			}
		}
		while(j < arr.length) {
			arr[j] = 0;
			j++;
		}
	}
	public static void main(String[] args) {
		int[] arr = {0,1,0,2,0,0,2,5,10};
		moveZeros2(arr);
		System.out.println(Arrays.toString(arr));
	}
}
