class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        List<Integer> up = new ArrayList<>(nums.length);
        for (int num : nums) {
            up.add(num);
        }
        backtrack(new ArrayList<>(), up, res);
        return res;
    }

    void backtrack(List<Integer> p, List<Integer> up, List<List<Integer>> res) {
        if (up.size() == 0) {
            res.add(new ArrayList<>(p.subList(0, p.size())));
            return;
        }

        p.add(up.get(0));
        // take it
        backtrack(p, new ArrayList<>(up.subList(1, up.size())), res);
        p.removeLast();

        // leave it
        backtrack(p, new ArrayList<>(up.subList(1, up.size())), res);
    }
}