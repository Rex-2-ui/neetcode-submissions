class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        # key = sorted letters, value = words with those letters
        groups = defaultdict(list)

        for word in strs:
            key = "".join(sorted(word))  # sorted letters as key
            groups[key].append(word)

        return list(groups.values())