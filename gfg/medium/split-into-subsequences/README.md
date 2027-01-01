# Split into Sorted Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an **arr** [] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.

 **Note:** A subsequence is formed by deleting zero or more elements from the array without changing the relative order of the remaining elements.

 **Examples:** 

```
Input: arr[] = [3, 5, 1, 2]
Output: 2
Explanation: We can split the array into two subsequences. [3, 1], [5, 2] Both are strictly decreasing subsequence.

``` ```
Input: arr[] = [3, 3, 3]
Output: 3
Explanation: We need strictly decreasing subsequences so 3 subsequence is required i.e. [3], [3] and [3].

```

## Solution

**Language:** Java  
**Runtime:** 0.78 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T02:05:22.812Z  

```java

import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : arr) {
            int low = 0, high = list.size();

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (list.get(mid) > num) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            if (low == list.size()) {
                list.add(num);
            } else {
                list.set(low, num);
            }
        }

        return list.size();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-into-subsequences/1)