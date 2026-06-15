import java.util.*;

public class Main
{
    public static void main(String[] args) {

        // FIXED: Correct way to create ArrayList with values
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(2, 5, 6, 7));
        ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(2, 34, 5, 67, 8));

        int i = 0, j = 0, k = 0;
        int recentAdded = Integer.MIN_VALUE;
        List<Integer> res = new ArrayList<>();

        while (i < arr1.size() && j < arr2.size() && k < arr3.size()) {

            if (arr1.get(i).equals(arr2.get(j)) && arr2.get(j).equals(arr3.get(k))) {

                if (!arr1.get(i).equals(recentAdded)) {
                    res.add(arr1.get(i));
                    recentAdded = arr1.get(i);
                }

                i++; j++; k++;
            } 
            else {
                int smallest = Math.min(arr1.get(i), Math.min(arr2.get(j), arr3.get(k)));

                if (smallest == arr1.get(i)) i++;
                else if (smallest == arr2.get(j)) j++;
                else k++;
            }
        }
        
        System.out.println(res);
    }
}
