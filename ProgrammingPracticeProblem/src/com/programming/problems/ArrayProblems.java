package com.programming.problems;

import java.util.Arrays;

public class ArrayProblems {

	
	public static void main(String[] args) {
	
		
		Integer [] arr = {1,5,6,4,4,3,9,18,19,18,45};
		//reverseArray(arr);
//		removeDuplicatesFromArray(arr);
//		moveZeroToEnd(arr);
		findLargestAndSecondLargest(arr);
	}
	
	/**
	 * 1.used two pointer method to reverse array
	 * 2.from left and right using
	 * 3.used shifting operation
	 * */
	public static void reverseArray(Integer []arr) {
		System.out.println("array before reverese "+Arrays.asList(arr).toString());
		for (int left = 0, right = arr.length - 1; left < right; left++, right--) {
			int temp = arr[left];
			arr[left]=arr[right];
			arr[right] = temp;
		}
		System.out.println("array after reverese "+Arrays.asList(arr).toString());
	}
	/**
	 * 
	 **/
	public static void removeDuplicatesFromArray(Integer []arr) {
		System.out.println("array befor removeDuplicatesFromArray "+Arrays.asList(arr).toString());
		int left  = 0;
		for(int right  = 0;right <arr.length;right ++) {
			if(arr[right] != (arr[left])) {
				arr[left ]=arr[right ];
				left++;
			}
		}
		System.out.println("array after removeDuplicatesFromArray "+Arrays.asList(Arrays.copyOf(arr,left )).toString());
	}
	/**
	 * 1.used shifting
	 * */
	public static void moveZeroToEnd(Integer []arr) {
		System.out.println("array after moveZero "+Arrays.asList(arr).toString());
		int right=0;
		for(int left = 0;left<arr.length;left++) {
			if(arr[left]!=0) {
				int temp = arr[right];
				arr[right]=arr[left];
				arr[left]=temp;
				right++;
			}
		}
		System.out.println("array after moveZero "+Arrays.asList(arr).toString());
	}
	
	/**
	 * 
	 * */
	public static void findLargestAndSecondLargest(Integer []arr) {
		int largest = Integer.MIN_VALUE;
	    int secondLargest = Integer.MIN_VALUE;
		for(int i = 0; i<arr.length;i++) {
			if(arr[i]>largest) {
				secondLargest=largest;
				largest =arr[i];
			}else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
		}
		System.out.println("largest element in array{}"+largest);
		System.out.println("second largest element in array{}"+secondLargest);
	}
	
}
