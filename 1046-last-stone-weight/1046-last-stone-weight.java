import java.util.*;

class Solution {
    public int lastStoneWeight(int[] stones) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int x : stones) {
            list.add(x);
        }

        while (list.size() > 1) {

            Collections.sort(list);

            int a = list.remove(list.size() - 1);
            int b = list.remove(list.size() - 1);

            if (a != b) {
                list.add(a - b);
            }
        }

        if (list.size() == 0) {
            return 0;
        }

        return list.get(0);
    }
}