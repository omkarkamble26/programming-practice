package com.programming.integer;

public class MaxSubArray {

	public static void main(String[] args) {

		// Given an integer array nums,
		// find the contiguous subarray (containing at least one number) which has the
		// largest sum, and return its sum.”

		/*
		 * [10] [10, 20] [10, 20, 30] [10, 20, 30, 40]
		 * 
		 * [20] [20, 30] [20, 30, 40]
		 * 
		 * [30] [30, 40]
		 * 
		 * [40]
		 */
		int[] nums = { 10, 20, 30, 40 };
		Integer maxSubArrayApproach1 = maxSubArrayApproach1(nums);
		Integer maxSubArrayApproach2 = maxSubArrayApproach2(nums);

		System.out.println("maxSubArrayApproach1>>" + maxSubArrayApproach1);
		System.out.println("maxSubArrayApproach1>>" + maxSubArrayApproach2);

	}

	/*
	 * Brute force approach time complexity o(n2)
	 **/
	public static Integer maxSubArrayApproach2(int[] nums) {
		Integer maxSum = nums[0];
		for (int i = 0; i < nums.length; i++) {
			int sum = 0;
			for (int j = i; j < nums.length; j++) {
				sum += nums[j];
//				System.out.println("sum::" + sum);
				maxSum = Math.max(maxSum, sum);
			}
		}

		return maxSum;
	}

	/*
	 * kadane algorithm Best approach time complexity O(n)
	 */
	public static Integer maxSubArrayApproach1(int[] nums) {
		int currentSum = nums[0];
		int maxSum = nums[0];
		for (int i = 1; i < nums.length; i++) {
			currentSum = Math.max(nums[i], currentSum + nums[i]);
			System.out.println("currentSum>>" + currentSum);
			maxSum = Math.max(maxSum, currentSum);
		}
		return maxSum;

	}

}
