
public class StringTools {

    public static String safeSlice(String s, int start, int end) {
        if (s == null) throw new IllegalArgumentException("null s");
        int n = s.length();
        if (start < 0) start = 0;
        if (end > n) end = n;
        if (start >= end) return "";
        return s.substring(start, end);
    }
}
