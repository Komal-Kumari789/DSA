class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> result = new ArrayList<>();
        int n = s.length();
        if (n <= 10) {
            return result;
        }

        int[] map = new int[128];
        map['A'] = 0;
        map['C'] = 1;
        map['G'] = 2;
        map['T'] = 3;

        final int MASK = (1 << 20) - 1;
        int hash = 0;
        Set<Integer> seen = new HashSet<>();
        Set<Integer> added = new HashSet<>();

        for (int i = 0; i < n; i++) {
            hash = ((hash << 2) & MASK) | map[s.charAt(i)];
            if (i >= 9) {
                if (!seen.add(hash) && added.add(hash)) {
                    result.add(s.substring(i - 9, i + 1));
                }
            }
        }

        return result;
    }
}