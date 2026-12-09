class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        if(strs.length == 0) return res;

        HashMap<String, List<String>> map = new HashMap<>();

        for(String str : strs) {
            String originalWord = str;

            char [] c = originalWord.toCharArray();

            Arrays.sort(c);

            String sortedWord = new String(c);

            if(!map.containsKey(sortedWord)) {
                map.put(sortedWord, new ArrayList<String>());
            }

            map.get(sortedWord).add(str);
        }

        for(List<String> list : map.values()) {
            res.add(list);
        }

        return res;

    }
}
