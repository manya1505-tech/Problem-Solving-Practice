
import java.util.*;

class Solution {
    public ArrayList<String> generateUsernames(String[] arr) {

        HashSet<String> used = new HashSet<>();

        // Reserve all original usernames
        for (String s : arr) {
            used.add(s);
        }

        HashMap<String, Integer> next = new HashMap<>();

        ArrayList<String> ans = new ArrayList<>();

        for (String s : arr) {

            if (!ans.contains(s)) {
                ans.add(s);
                continue;
            }

            int k = next.getOrDefault(s, 1);
            String candidate = s + k;

            while (used.contains(candidate)) {
                k++;
                candidate = s + k;
            }

            ans.add(candidate);
            used.add(candidate);

            next.put(s, k + 1);
        }

        return ans;
    }
}