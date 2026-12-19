package StringPrograms;

import java.util.ArrayList;

public class Subsets {

    static void sets(int arr[], int index, ArrayList<Integer> ans)
    {
        if(index == arr.length)
        {
            System.out.println(ans);
            return;
        }

        // Include the current element
        ans.add(arr[index]);
        sets(arr, index + 1, ans);

        // Backtracking
        ans.remove(ans.size() - 1);

        // Exclude the current element
        sets(arr, index + 1, ans);
    }

    public static void main(String args[])
    {
        int arr[] = {1, 2, 3};

        ArrayList<Integer> ans = new ArrayList<>();

        sets(arr, 0, ans);
    }
}
