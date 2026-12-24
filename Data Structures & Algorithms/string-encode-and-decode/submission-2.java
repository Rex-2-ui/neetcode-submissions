
class Solution {
    // ["hi", "a#b"] -> "2#hi3#a#b"
        public String encode(List<String> strs) {
                StringBuilder sb = new StringBuilder();
                        for (String s : strs) {
                                    sb.append(s.length()).append('#').append(s);
                                            }
                                                    return sb.toString();
                                                        }

                                                            public List<String> decode(String str) {
                                                                    List<String> result = new ArrayList<>();
                                                                            int i = 0; // start of the next length number

                                                                                    while (i < str.length()) {
                                                                                                int hash = str.indexOf('#', i);      // end of the number
                                                                                                            int len = Integer.parseInt(str.substring(i, hash));
                                                                                                                        int start = hash + 1;                // word begins here
                                                                                                                                    result.add(str.substring(start, start + len));
                                                                                                                                                i = start + len;                     // skip to next chunk
                                                                                                                                                        }
                                                                                                                                                                return result;
                                                                                                                                                                    }
                                                                                                                                                                    }
