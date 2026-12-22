class Solution {
    public int minDeletion(String s, int k) {
        int cnt = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if(map.size() <= k) return 0;

        List<Map.Entry<Character, Integer>> list =
            new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue());

        for(Map.Entry<Character, Integer> entry : list) {
            if(map.size() > k) {
                cnt += entry.getValue();
                map.remove(entry.getKey());
            }
        }

        return cnt;
    }
}