package twopointerarray;

public class demo {
	public static int maxElement(int[] arr, int target) {
		int max = arr[0];
		
		for(int i = 1; i < arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
		
	}
	public static void main(String[] args) {
		int[] arr = {3,7,2,9,5};
		int target = 9;
		
		System.out.println(maxElement(arr, target));
	}

}
