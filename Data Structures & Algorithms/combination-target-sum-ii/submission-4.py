class Solution:
    def combinationSum2(self, candidates: List[int], target: int) -> List[List[int]]:
        self.res = []
        self.count = defaultdict(int)
        cur = []
        A = []
        for num in candidates:
            if self.count[num] == 0:
                A.append(num)
            self.count[num] += 1
        self.backtrack(A, target, cur, 0)
        return self.res

    def backtrack(self, candidates, target, cur, i):
        if target == 0:
            self.res.append(cur.copy())
            return
        if target < 0 or i >= len(candidates):
            return
        if self.count[candidates[i]] > 0:
            cur.append(candidates[i])
            self.count[candidates[i]] -= 1
            self.backtrack(candidates, target - candidates[i], cur, i)
            self.count[candidates[i]] += 1
            cur.pop()
        self.backtrack(candidates, target, cur, i + 1)