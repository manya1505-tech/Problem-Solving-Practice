# Initial Arrangement of Cards

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given **n** cards numbered from **1** to **n**, find an initial arrangement of these cards such that the following process removes the cards in the order 1, 2, 3, …, n.

Do the following for every number k from 1 to n:

- Move the first k cards one at a time. Each time, take the card from the front and place it at the back of the deck.
- After performing these k moves, remove the card at the front of the deck.
- The removed card must be equal to k. If it is, continue to the next value of k. Otherwise, the arrangement is invalid.

Return the initial arrangement of the cards.

 **Note:** Exactly one valid arrangement exists for every n.

 **Examples:** 

```
Input: n = 4
Output: [2, 1, 4, 3]
Explanation:
We initially have [2, 1, 4, 3]
Step1, we move the first card to the end. Deck now is: [1, 4, 3, 2]
Step2, we get 1. Hence we remove it. Deck now is: [4, 3, 2]
Step3, we move the 2 front cards one by one to the end ([4, 3, 2] -> [3, 2, 4] -> [2, 4, 3]). Deck now is: [2, 4, 3]
Step4, we get 2. Hence we remove it. Deck now is: [4, 3]
Step5, we move the first 3 cards, [4, 3] -> [3, 4] -> [4, 3] -> [3, 4]. Deck now is: [3, 4] 
Step6, we get 3. Hence we remove it. Deck now is: [4]. Finally, we're left with a single card and thus, we stop. 
``` ```
Input: n = 3
Output: [3, 1, 2]
Explanation:
We initially have [3, 1, 2]
Step1, we move the first card to the end. Deck now is: [1, 2, 3]
Step2, we get 1. Hence we remove it. Deck now is: [2, 3]
Step3, we move the 2 front cards one by one to the end ([2, 3] -> [3, 2] -> [2, 3]). Deck now is: [2, 3]
Step4, we get 2. Hence we remove it. Deck now is: [3]. Finally, we're left with single card and thus, we stop.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T02:03:43.148Z  

```java

import java.util.*;

class Solution {

    static class Node {
        int val, priority, size;
        Node left, right;

        Node(int val, int priority) {
            this.val = val;
            this.priority = priority;
            this.size = 1;
        }
    }

    int size(Node t) {
        return t == null ? 0 : t.size;
    }

    void update(Node t) {
        if (t != null) {
            t.size = 1 + size(t.left) + size(t.right);
        }
    }

    Node merge(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;

        if (a.priority > b.priority) {
            a.right = merge(a.right, b);
            update(a);
            return a;
        } else {
            b.left = merge(a, b.left);
            update(b);
            return b;
        }
    }

    Node[] split(Node t, int k) {
        if (t == null) return new Node[]{null, null};

        if (size(t.left) >= k) {
            Node[] p = split(t.left, k);
            t.left = p[1];
            update(t);
            return new Node[]{p[0], t};
        } else {
            Node[] p = split(t.right, k - size(t.left) - 1);
            t.right = p[0];
            update(t);
            return new Node[]{t, p[1]};
        }
    }

    void inorder(Node t, ArrayList<Integer> ans) {
        if (t == null) return;

        inorder(t.left, ans);
        ans.add(t.val);
        inorder(t.right, ans);
    }

    public ArrayList<Integer> rotation(int n) {
        Node root = null;
        Random random = new Random(42);

        for (int i = n; i >= 1; i--) {
            root = merge(new Node(i, random.nextInt()), root);

            int r = i % size(root);

            if (r > 0) {
                Node[] p = split(root, size(root) - r);
                root = merge(p[1], p[0]);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        inorder(root, ans);

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/card-rotation5834/1)