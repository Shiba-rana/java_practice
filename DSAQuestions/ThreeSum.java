package DSAQuestions;
import java.util.*;

public class ThreeSum {

    public static void threeSum(int[] nums, int target, int n) {
        Arrays.sort(nums);
        for(int i = 0; i < n; i++) {
            if(i == 0 || nums[i] != nums[i-1]) {
                int j = i + 1, k = n - 1;
                int tar = target - nums[i];
                while(j < k) {
                    if(nums[j] + nums[k] == tar) {
                        System.out.println(nums[i] + " " + nums[j] + " "  + nums[k]);
                        while(j < k && nums[j] == nums[j+1]) j++;
                        while(j < k && nums[k] == nums[k-1]) k--;
                        j++;
                        k--;

                    } else if(nums[j] + nums[k] < tar) {
                        j++;
                    } else {
                        k--;
                    }
                }
            }
        }
    }


    public static void main(String[] args) {

        int[] nums = {-1, 0, 1, 2, -1, -4};
        int target = 0;
        int n = nums.length;
        threeSum(nums, target, n);

    }
}