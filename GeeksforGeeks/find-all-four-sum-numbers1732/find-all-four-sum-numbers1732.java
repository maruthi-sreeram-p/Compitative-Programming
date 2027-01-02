class Solution {
    public ArrayList<ArrayList<Integer>> fourSum(int[] arr, int target) {

        int n = arr.length;

        Arrays.sort(arr);

        ArrayList<ArrayList<Integer>> ls = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (i > 0 && arr[i] == arr[i - 1]) continue;

            for (int j = i + 1; j < n; j++) {

                if (j > i + 1 && arr[j] == arr[j - 1]) continue;

                int k = j + 1;
                int l = n - 1;

                while (k < l) {

                    long sum = (long) arr[i] + arr[j] + arr[k] + arr[l];

                    if (sum > target) {
                        l--;
                    }
                    else if (sum < target) {
                        k++;
                    }
                    else {

                        ArrayList<Integer> li = new ArrayList<>();

                        li.add(arr[i]);
                        li.add(arr[j]);
                        li.add(arr[k]);
                        li.add(arr[l]);

                        ls.add(li);

                        k++;
                        l--;

                        while (k < l && arr[k] == arr[k - 1]) k++;

                        while (k < l && arr[l] == arr[l + 1]) l--;
                    }
                }
            }
        }

        return ls;
    }
}