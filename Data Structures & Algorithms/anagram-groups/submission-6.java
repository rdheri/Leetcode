class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        if(strs.length == 0) return res;

        HashMap<String, List<String>> map = new HashMap<>();

        for(String str : strs) {

            char [] c = str.toCharArray();

            Arrays.sort(c);

            String sortedWord = new String(c);

            map.computeIfAbsent(sortedWord, k -> new ArrayList<String>()).add(str);
        }

        for(List<String> list : map.values()) {
            res.add(list);
        }

        return res;

    }
}
