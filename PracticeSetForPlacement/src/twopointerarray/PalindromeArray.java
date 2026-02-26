
// Check Palindrome Array
// Check whether an array reads the same from both ends.


package twopointerarray;

public class PalindromeArray {
	public static boolean isPalindrome(int[] arr) {
		
		int start = 0;
		int end = arr.length - 1;
		
		while(start < end) {
			
			if(arr[start] != arr[end]) {
				return false;
			}
			start++;
			end--;
			
			
		}
		
		return true;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,3,2,1};
		int[] arr2 = {1, 2, 3, 4, 5};
		System.out.println(isPalindrome(arr));
		System.out.println(isPalindrome(arr2));
		
		
		
	}
}
