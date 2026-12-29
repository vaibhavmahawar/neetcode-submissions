class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean word = false;
}
class Trie {
    TrieNode root = new TrieNode();
    Trie(String[] words) {
        for (String w : words) {
            TrieNode curr = root;
            for (char c : w.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    curr.children[c - 'a'] = new TrieNode();
                }
                curr = curr.children[c - 'a'];
            }
            curr.word = true;
        }
    }
}
class Solution {
    int dp[];
    TrieNode trie;
    String s;
    public int minExtraChar(String s, String[] dictionary) {
        this.s = s;
        this.dp = new int[s.length() + 1];
        Arrays.fill(dp, -1);
        dp[s.length()] = 0;
        trie = new Trie(dictionary).root;
        return dfs(0);
    }
    private int dfs(int i) {
        if (dp[i] != -1) {
            return dp[i];
        }
        int res = 1 + dfs(i + 1);
        TrieNode curr = trie;
        for (int j = i; j < s.length(); j++) {
            if (curr.children[s.charAt(j) - 'a'] == null) {
                break;
            }
            curr = curr.children[s.charAt(j) - 'a'];
            if (curr.word) {
                res = Math.min(res, dfs(j + 1));
            }
        }
        dp[i] = res;
        return res;
    }
}