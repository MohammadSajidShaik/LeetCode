import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target)
    {
        //created a HashMap to store all the complements(difference) we need to reach the target
        HashMap<Integer, Integer> complements = new HashMap<>();

        //Iterating through all the values of nums array
        for (int i = 0; i < nums.length; i++)
        {
            //looking through the hashmap if the complement value alreay exists or null value
            Integer complementsIndex = complements.get(nums[i]);

            //complement value is not null if we found a match
            if(complementsIndex != null)
            {
                //will return the expected result of 2 indexvalues of nums required to reach the target   
                return new int[]{i, complementsIndex};
            }

            //If match is not found will add the nums value to hashmap
            complements.put(target - nums[i], i);
        }

        throw new IllegalArgumentException("No Match Found");
    }
}
