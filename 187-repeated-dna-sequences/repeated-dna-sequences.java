class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> match = new HashSet<>();
        for (int i = 0; i+9 < s.length(); i++) {
            String sub_str = s.substring(i, i+10);
            if (seen.contains(sub_str)) {
                match.add(sub_str);
            } else {
                seen.add(sub_str);
            }
        }
        return new ArrayList<>(match);
    }
}