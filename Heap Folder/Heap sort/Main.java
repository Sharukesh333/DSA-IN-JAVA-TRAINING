class Solution {
    public void heapify(ArrayList<Integer> ar, int n, int i) {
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

    public void heapSort(int arr[]) {
        ArrayList<Integer> ar = new ArrayList<>();
        for (int x : arr)
            ar.add(x);
        int n = ar.size();
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(ar, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = ar.get(0);
            ar.set(0, ar.get(i));
            ar.set(i, temp);
            heapify(ar, i, 0);
        }
        for (int i = 0; i < n; i++)
            arr[i] = ar.get(i);
    }
}
