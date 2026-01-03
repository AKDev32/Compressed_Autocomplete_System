package compression;

import java.util.*;

public class LZ77 {

    public static List<String> compress(String input) {
        List<String> tokens = new ArrayList<>();
        int i = 0;

        while (i < input.length()) {
            int maxLen = 0;
            int offset = 0;

            for (int j = Math.max(0, i - 20); j < i; j++) {
                int len = 0;
                while (i + len < input.length()
                        && input.charAt(j + len) == input.charAt(i + len)) {
                    len++;
                }
                if (len > maxLen) {
                    maxLen = len;
                    offset = i - j;
                }
            }

            if (maxLen > 1) {
                tokens.add(offset + "|" + maxLen);
                i += maxLen;
            } else {
                tokens.add(String.valueOf(input.charAt(i)));
                i++;
            }
        }
        return tokens;
    }

    public static String decompress(List<String> tokens) {
        StringBuilder sb = new StringBuilder();

        for (String token : tokens) {
            if (token.contains("|")) {
                String[] parts = token.split("\\|");
                int offset = Integer.parseInt(parts[0]);
                int len = Integer.parseInt(parts[1]);
                int start = sb.length() - offset;
                for (int i = 0; i < len; i++) {
                    sb.append(sb.charAt(start + i));
                }
            } else {
                sb.append(token);
            }
        }
        return sb.toString();
    }
}
