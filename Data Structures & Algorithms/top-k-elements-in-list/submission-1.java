

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
            // number -> how many times it appears
                    Map<Integer, Integer> count = new HashMap<>();
                            for (int n : nums) {
                                        count.put(n, count.getOrDefault(n, 0) + 1);
                                                }

                                                        // buckets[i] = numbers that appear exactly i times
                                                                List<List<Integer>> buckets = new ArrayList<>();
                                                                        for (int i = 0; i <= nums.length; i++) {
                                                                                    buckets.add(new ArrayList<>());
                                                                                            }
                                                                                                    for (int n : count.keySet()) {
                                                                                                                buckets.get(count.get(n)).add(n);
                                                                                                                        }

                                                                                                                                // go from most frequent to least, stop at k
                                                                                                                                        int[] result = new int[k];
                                                                                                                                                int filled = 0;
                                                                                                                                                        for (int i = nums.length; i > 0 && filled < k; i--) {
                                                                                                                                                                    for (int n : buckets.get(i)) {
                                                                                                                                                                                    result[filled++] = n;
                                                                                                                                                                                                    if (filled == k) break;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                return result;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    }