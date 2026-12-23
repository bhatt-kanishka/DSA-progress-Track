

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        
        // Quick pruning: valid IP length must be between 4 and 12
        if (s.length() < 4 || s.length() > 12) {
            return result;
        }
        
        backtrack(s, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String s, int index, int segmentCount, StringBuilder currentIP, List<String> result) {
        // Base case: 4 segments formed
        if (segmentCount == 4) {
            if (index == s.length()) {
                result.add(currentIP.toString());
            }
            return;
        }

        int originalLength = currentIP.length();

        // Try segment lengths of 1, 2, or 3
        for (int len = 1; len <= 3; len++) {
            if (index + len > s.length()) {
                break;
            }

            String segment = s.substring(index, index + len);
            
            if (isValid(segment)) {
                if (segmentCount > 0) {
                    currentIP.append('.');
                }
                currentIP.append(segment);

                backtrack(s, index + len, segmentCount + 1, currentIP, result);

                // Backtrack: reset StringBuilder to its previous length
                currentIP.setLength(originalLength);
            }
        }
    }

    private boolean isValid(String segment) {
        // Check for leading zero
        if (segment.length() > 1 && segment.charAt(0) == '0') {
            return false;
        }
        // Check numeric range (0 to 255)
        int val = Integer.parseInt(segment);
        return val >= 0 && val <= 255;
    }
}

