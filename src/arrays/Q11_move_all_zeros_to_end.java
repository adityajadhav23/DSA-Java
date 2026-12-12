package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q11_move_all_zeros_to_end {
    public static void main(String[] args) {
        int[] nums = {1,0,4,0,2};
        int insertIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                nums[insertIndex] = nums[i];
                insertIndex++;
            }
        }

        while(insertIndex < nums.length){
            nums[insertIndex] = 0;
            insertIndex++;
        }

        System.out.println(Arrays.toString(nums));
    }
}
