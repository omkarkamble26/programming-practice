package com.programming.integer;

import java.util.Arrays;

public class MoveAllNonZeroElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] nums = { 0, 1, 0, 3, 12, 89, 234, 0, 0, 987, 23400, 0, 234, 0, 8, 8900, 0, 0 };
		MoveAllNonZeroElementsStart(nums);
		MoveAllNonZeroElementsEnd(nums);
	}

	/*
	 * used 2 pointer 1 pointer for searching or iterating over array from finding
	 * non zero elements 2 pointer for
	 */
	public static void MoveAllNonZeroElementsStart(int[] nums) {
		System.out.println("array before " + Arrays.toString(nums));
		int right = 0;
		for (int left = 0; left < nums.length; left++) {
			if (nums[left] != 0) {
				// swap
				int temp = nums[left];
				nums[left] = nums[right];
				nums[right] = temp;
				// increment right to next position
				right++;
			}
		}
		System.out.println("array after " + Arrays.toString(nums));
	}

	public static void MoveAllNonZeroElementsEnd(int[] nums) {
		System.out.println("array before " + Arrays.toString(nums));
		int right = 0;
		for (int left = 0; left < nums.length; left++) {
			if (nums[left] == 0) {
				// swap
				int temp = nums[left];
				nums[left] = nums[right];
				nums[right] = temp;
				// increment right to next position
				right++;
			}
		}
		System.out.println("array after " + Arrays.toString(nums));
	}

}
