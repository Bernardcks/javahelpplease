import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.IntFunction;

/**
 * Demonstration of all provided snippets in one place.
 * Uncomment imports in your snippets as needed; here they are explicit for clarity.
 */
public class SampleSnippets {

    public static void main(String[] args) throws IOException {
        System.out.println("=== Scanner helpers ===");
        Scanner sc = newScanner();
        // Simulate input via a string for demo
        try (Scanner fake = new Scanner("42\nhello world\n")) {
            System.out.println("readInt => " + readInt(fake));
            System.out.println("readLine => " + readLine(fake));
        }

        System.out.println("\n=== File IO helpers ===");
        Path tmp = Files.createTempFile("demo", ".txt");
        writeString(tmp, "line1\nline2");
        List<String> lines = readLines(tmp);
        System.out.println("readLines => " + lines);
        writeLines(tmp, Arrays.asList("A", "B"));
        System.out.println("writeLines => " + Files.readAllLines(tmp));

        System.out.println("\n=== Map flipping ===");
        Map<String, Integer> m = new HashMap<>();
        m.put("alice", 1);
        m.put("bob", 1);
        m.put("carol", 2);
        System.out.println("before map => " + m);
        Map<Integer, Set<String>> flipped = flipToSet(m);
        System.out.println("after flipToSet => " + flipped);
        Map<String, String> oneToOne = Map.of("a", "x", "b", "y");
        System.out.println("flipOneToOne => " + flipOneToOne(oneToOne));

        System.out.println("\n=== Char frequency ===");
        System.out.println("charFreq('aabc') => " + charFreq("aabc"));

        System.out.println("\n=== Conversions ===");
        System.out.println("toInt('12',-1) => " + toInt("12", -1));
        System.out.println("toInt('oops',-1) => " + toInt("oops", -1));
        System.out.println("charCode('A') => " + charCode('A'));

        System.out.println("\n=== Iterator helpers ===");
        List<Integer> nums = new ArrayList<>(Arrays.asList(1,2,3,4));
        System.out.print("iterate: ");
        iterate(nums); // does nothing visible in this demo
        printAll(nums, ", ");
        List<Integer> removed = removeIf(nums, n -> n % 2 == 0);
        System.out.println("after removeIf evens => list:" + nums + " removed:" + removed);

        System.out.println("\n=== Comparators ===");
        List<String> names = new ArrayList<>(List.of("bob", "alice", "ann"));
        Comparator<String> cmp = Comparator.comparingInt(String::length).thenComparing(s -> s);
        names.sort(cmp);
        System.out.println("comp-lambda sorted => " + names);

        Comparator<String> anon = new Comparator<String>() {
            @Override public int compare(String a, String b) { return a.compareTo(b); }
        };
        names.sort(anon.reversed());
        System.out.println("comp-anon reversed => " + names);

        System.out.println("comp-chain demo (flag->score->name)");
        // simple inline demo using lambdas similar to chain pattern
        record Player(String name, boolean special, int score) {}
        List<Player> players = new ArrayList<>(List.of(
                new Player("anna", true, 10),
                new Player("bob", false, 20),
                new Player("cara", true, 5)));
        players.sort((a,b) -> {
            int flag = Boolean.compare(b.special, a.special);
            if (flag != 0) return flag;
            int scoreDiff = Integer.compare(b.score, a.score);
            if (scoreDiff != 0) return scoreDiff;
            return a.name.compareTo(b.name);
        });
        System.out.println("comp-chain => " + players);

        System.out.println("\n=== Comparable template ===");
        System.out.println("See InnerComparable.compareTo result => " + new InnerComparable(1, "a").compareTo(new InnerComparable(2, "a")));

        System.out.println("\n=== LocalDate helpers ===");
        LocalDate d1 = parseDate("01/01/2020");
        LocalDate d2 = parseDate("05/01/2020");
        System.out.println("parseDate => " + d1);
        System.out.println("daysBetween => " + daysBetween(d1, d2));
        System.out.println("shiftDate +2days => " + shiftDate(d1, 2, 0, 0));

        System.out.println("\n=== String joining ===");
        List<String> words = List.of("hello", "java", "snips");
        System.out.println("joinStrings => " + joinStrings(words, " "));
        System.out.println("joinLoop => " + joinLoop(words, "-"));

        System.out.println("\n=== Hex helpers ===");
        System.out.println("intToHex(255) => " + intToHex(255));
        System.out.println("hexToInt('ff') => " + hexToInt("ff"));

        System.out.println("\n=== Array/List conversions ===");
        int[] prim = {1,2,3};
        System.out.println("boxArray => " + Arrays.toString(boxArray(prim)));
        String[] arr = {"x", "y"};
        System.out.println("asList => " + asList(arr));
        List<String> list = new ArrayList<>(List.of("a","b"));
        System.out.println("listToArray => " + Arrays.toString(listToArray(list, String[]::new)));
        System.out.println("immutableCopy => " + immutableCopy(list));
        List<Object> mixed = List.of("s", 1, 2L);
        System.out.println("filterType (Strings) => " + filterType(mixed, String.class));

        System.out.println("\n=== Time diff HH:mm:ss ===");
        System.out.println("timeDiff('01:00:00','02:30:00') => " + timeDiff("01:00:00", "02:30:00"));

        System.out.println("\n=== equals/hashCode/toString block ===");
        SampleSnippets obj = new SampleSnippets();
        System.out.println("equals self => " + obj.equals(obj));
        System.out.println("hashCode => " + obj.hashCode());
        System.out.println("toString => " + obj.toString());
    }

    // --- Scanner helpers ---
    public static Scanner newScanner() { return new Scanner(System.in); }
    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) sc.nextLine();
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }
    public static String readLine(Scanner sc) { return sc.hasNextLine() ? sc.nextLine() : ""; }

    // --- File IO helpers ---
    public static List<String> readLines(Path path) throws IOException { return Files.readAllLines(path); }
    public static void writeLines(Path path, List<String> lines) throws IOException { Files.write(path, lines); }
    public static void writeString(Path path, String content) throws IOException { Files.writeString(path, content); }

    // --- Map flipping ---
    public static <K,V> Map<V, Set<K>> flipToSet(Map<K,V> src) {
        Map<V, Set<K>> res = new HashMap<>();
        for (var e : src.entrySet()) {
            res.computeIfAbsent(e.getValue(), k -> new HashSet<>()).add(e.getKey());
        }
        return res;
    }
    public static <K,V> Map<V,K> flipOneToOne(Map<K,V> src) {
        Map<V,K> res = new HashMap<>();
        for (var e : src.entrySet()) {
            if (res.containsKey(e.getValue())) throw new IllegalArgumentException("duplicate value");
            res.put(e.getValue(), e.getKey());
        }
        return res;
    }

    // --- Char frequency ---
    public static Map<Integer, Set<Character>> charFreq(String text) {
        if (text == null) throw new IllegalArgumentException("String cannot be null");
        Map<Integer, Set<Character>> result = new HashMap<>();
        if (text.isEmpty()) return result;
        char[] arr = text.toCharArray();
        Arrays.sort(arr);
        int count = 1; char cur = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == cur) count++; else { result.computeIfAbsent(count,k->new HashSet<>()).add(cur); cur = arr[i]; count = 1; }
        }
        result.computeIfAbsent(count,k->new HashSet<>()).add(cur);
        return result;
    }

    // --- Conversions ---
    public static int toInt(String text, int fallback) { try { return Integer.parseInt(text); } catch (Exception e) { return fallback; } }
    public static long toLong(String text, long fallback) { try { return Long.parseLong(text); } catch (Exception e) { return fallback; } }
    public static double toDouble(String text, double fallback) { try { return Double.parseDouble(text); } catch (Exception e) { return fallback; } }
    public static boolean toBool(String text, boolean fallback) { return text == null ? fallback : Boolean.parseBoolean(text); }
    public static int charCode(char c) { return (int) c; }

    // --- Iterator helpers ---
    public static <T> void iterate(Iterable<T> data) { Iterator<T> it = data.iterator(); while (it.hasNext()) { it.next(); } }
    public static <T> void printAll(Iterable<T> data, String sep) {
        Iterator<T> it = data.iterator(); boolean first = true;
        while (it.hasNext()) { if (!first) System.out.print(sep); System.out.print(it.next()); first = false; }
        System.out.println();
    }
    public static <T> List<T> removeIf(Iterable<T> data, java.util.function.Predicate<T> isBad) {
        List<T> removed = new ArrayList<>(); Iterator<T> it = data.iterator();
        while (it.hasNext()) { T item = it.next(); if (isBad.test(item)) { removed.add(item); it.remove(); } }
        return removed;
    }

    // --- Comparable template ---
    static class InnerComparable implements Comparable<InnerComparable> {
        int key; String name;
        InnerComparable(int k, String n) { key = k; name = n; }
        @Override public int compareTo(InnerComparable o) { int cmp = Integer.compare(this.key, o.key); return cmp != 0 ? cmp : this.name.compareTo(o.name); }
    }

    // --- Date helpers ---
    public static LocalDate parseDate(String text) { DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy"); return LocalDate.parse(text, fmt); }
    public static long daysBetween(LocalDate start, LocalDate end) { return java.time.temporal.ChronoUnit.DAYS.between(start, end); }
    public static LocalDate shiftDate(LocalDate date, int days, int months, int years) { return date.plusYears(years).plusMonths(months).plusDays(days); }

    // --- String joining ---
    public static String joinStrings(Collection<String> parts, String delim) { return parts.stream().collect(java.util.stream.Collectors.joining(delim)); }
    public static String joinLoop(Collection<String> parts, String delim) {
        StringBuilder sb = new StringBuilder(); boolean first = true;
        for (String p : parts) { if (!first) sb.append(delim); sb.append(p); first = false; }
        return sb.toString();
    }

    // --- Hex helpers ---
    public static String intToHex(int value) { return Integer.toHexString(value); }
    public static int hexToInt(String hex) { return Integer.parseInt(hex, 16); }

    // --- Array/List conversions ---
    public static Integer[] boxArray(int[] values) { return Arrays.stream(values).boxed().toArray(Integer[]::new); }
    public static <T> List<T> asList(T[] arr) { return Arrays.asList(arr); }
    public static <T> T[] listToArray(List<T> list, IntFunction<T[]> ctor) { return list.toArray(ctor.apply(list.size())); }
    public static <T> List<T> immutableCopy(List<T> src) { return Collections.unmodifiableList(new ArrayList<>(src)); }
    public static <T> List<T> filterType(List<?> items, Class<T> clazz) { List<T> res = new ArrayList<>(); for (Object o : items) if (clazz.isInstance(o)) res.add(clazz.cast(o)); return res; }

    // --- Time diff ---
    public static String timeDiff(String t1, String t2) { long s1 = getSeconds(t1); long s2 = getSeconds(t2); return toTimeString(Math.abs(s1 - s2)); }
    private static long getSeconds(String time) { String[] p = time.split(":"); long h=Long.parseLong(p[0]), m=Long.parseLong(p[1]), s=Long.parseLong(p[2]); return h*3600+m*60+s; }
    private static String toTimeString(long total) { long s=total%60; long m=(total/60)%60; long h=total/3600; return String.format("%02d:%02d:%02d", h, m, s); }

    // --- equals/hashCode/toString ---
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof SampleSnippets)) return false; return true; }
    @Override public int hashCode() { return Objects.hash(1); }
    @Override public String toString() { return "SampleSnippets"; }
}
