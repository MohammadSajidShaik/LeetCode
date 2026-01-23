import java.util.*;

/**
 * LeetCode 217 - Contains Duplicate
 *
 * Approach:
 * We are using a HashSet to store all the unique elements from a array
 * If an element cannot be added to the set, it is a duplicate.
 * Iterating all the elements from the Set 
 * if Set contains the element will return true
 * Add the element after each check
 * if not satisfying the condition will return false.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */


public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums)
    {
        Set<Integer> num = new HashSet<>();

        for(int i: nums)
        {
            if(num.contains(i))
            {
                return true;
            }
            num.add(i);
        }
        return false;
    }
}
