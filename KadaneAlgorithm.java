public class TwoPointerExample {
    // Example: Find if there are two numbers in a sorted array that sum to target
    public static boolean twoSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }
    
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        int target = 9;
        System.out.println("Two numbers sum to " + target + ": " + twoSum(nums, target));
    }
}