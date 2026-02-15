import java.util.*;
/*
- will use a HashMap to store the values and return the value
- Iterate through the string array in the input array
- create a char Array and add each value of strs
- sort the values using Arrays.sort() so anagrams produce same key
- convert the char Array back to a string(Key)
- if key does not exists in the map, create a new list.
- if we have the key in the map -> add the i value in the map for the respective key.
*/

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        // create a Hashmap
        HashMap<String, List> map = new HashMap<>();

        // Iterate through the strs[]
        for (String s : strs) {
            // convert the str into char
            char[] c = s.toCharArray();
            // sort the char[]
            Arrays.sort(c);
            // convert back to String
            String key = String.valueOf(c);
            // if key contains not in map create a arraylist
            if (!map.containsKey(key))
                map.put(key, new ArrayList<>());
            map.get(key).add(s);
        }
        // creating an new arrayList and storing the values of map
        return new ArrayList<>(map.values());

    }
}