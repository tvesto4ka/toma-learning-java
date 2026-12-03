package basics;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        StringBuffer prefix = new StringBuffer(strs[0]);
        for (String str : strs) {
            StringBuffer currentPrefix = new StringBuffer();
            int minLength = prefix.length() < str.length() ? prefix.length() : str.length();
            for (int i = 0; i < minLength; i++) {
                if (prefix.charAt(i) == str.charAt(i)) {
                    currentPrefix.append(prefix.charAt(i));
                } else {
                    break;
                }
            }
            prefix = currentPrefix;
        }
        return prefix.toString();
    }

    private static void printStrings(String [] strs) {
        for (String str : strs) {
            System.out.print(str + ", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        //String[] strs = new String[]{"flower","flow","flight"};
        //String[] strs = new String[]{"dog","racecar","car"};
        String[] strs = new String[]{"cir","car"};
        printStrings(strs);
        System.out.println(longestCommonPrefix(strs));
    }
}
