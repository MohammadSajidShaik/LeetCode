/**
 * A class that provides functionality to check if two strings are anagrams of each other.
 * An anagram is a word or phrase formed by rearranging the letters of another word or phrase,
 * using all the original letters exactly once.
 */
public class Anagram {
    public boolean isAnagram(String s, String t)
    {
        if (s.length() != t.length())
        {
            return false;
        }

        int[] countArray = new int[26];

        for (int i = 0; i < s.length(); i++)
        {
            countArray[s.charAt(i) - 'a']++;
            countArray[t.charAt(i) - 'a']++;
        }

        for (int i : countArray)
        {
            if ( i != 0)
            {
                return false;
            }
        }

        return true;
    }
}
