
public class main {
    public static void main(String[] args) {
        System.out.println("=== Test manuel de safeSlice ===");
        System.out.println(StringTools.safeSlice("hello", -1, 3));   // -> hel
        System.out.println(StringTools.safeSlice("hello", 1, 10));   // -> ello
        System.out.println(StringTools.safeSlice("hello", 4, 2));    // -> ""

        System.out.println("\n=== Test manuel de isLeapYear ===");
        System.out.println("2023 -> " + DateUtils.isLeapYear(2023)); // false
        System.out.println("2024 -> " + DateUtils.isLeapYear(2024)); // true
        System.out.println("1900 -> " + DateUtils.isLeapYear(1900)); // false
        System.out.println("2000 -> " + DateUtils.isLeapYear(2000)); // true
    }
}
