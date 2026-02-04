public class BinarySearch {
    public static int SearchIterative(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = (low+high) / 2;
            if(nums[mid] == 0) {
                return mid;
            } else if(nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static int SearchRecursive(int[] nums, int target) {
        return SearchRecursiveHelper(nums, target, 0, nums.length - 1);
    }

    public static int SearchRecursiveHelper(int[] nums, int target, int low, int high) {
        int mid = (low+high) / 2;
        if(nums[mid] == target) {
            return mid;
        } else if(target < nums[mid]) {
            return SearchRecursiveHelper(nums, target, low, mid-1);
        } else {
            return SearchRecursiveHelper(nums, target, mid+1, high);
        }
    }
}
