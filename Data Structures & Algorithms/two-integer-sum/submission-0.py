class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        seen = {}  # number -> its index

        for i in range(len(nums)):
            need = target - nums[i]  # partner that would hit target

            if need in seen:
                # the stored index is earlier, so it goes first
                return [seen[need], i]

            seen[nums[i]] = i  # save after checking, so we never reuse i

        return []  # never reached, but returns empty list as fallback
