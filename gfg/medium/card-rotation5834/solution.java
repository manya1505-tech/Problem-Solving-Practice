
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
