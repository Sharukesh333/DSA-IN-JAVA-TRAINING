class Solution {
    // Function to return kth largest element from an array.
    
    public static void heapify(ArrayList<Integer> ar, int n, int i) {
        while (true) {
            int p = i;
            int lc = 2 * i + 1;
            int rc = 2 * i + 2;
            if (lc < n && ar.get(lc) > ar.get(p))
                p = lc;
            if (rc < n && ar.get(rc) > ar.get(p))
                p = rc;
            if (p == i)
                break;
            int temp = ar.get(i);
            ar.set(i, ar.get(p));
            ar.set(p, temp);
            i = p;
        }
    }

    public static int KthLargest(int arr[], int k) {
        int n = arr.length;
        ArrayList<Integer> ar = new ArrayList<>();
        for (int x : arr) ar.add(x);
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(ar, n, i);
        for (int i = 0; i < k - 1; i++) {
            int temp = ar.get(0);
            ar.set(0, ar.get(n - 1 - i));
            ar.set(n - 1 - i, temp);
            heapify(ar, n - 1 - i, 0);
        }
        return ar.get(0);
    }
    

}


import java.util.*;

class Solution {
    public int kthLargest(int[] arr, int K) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for (int num : arr) {
            pq.add(num);
            if (pq.size() > K)
                pq.poll();
        }
        
        return pq.peek();
    }
}