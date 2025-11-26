# VS Code Snippets Guide

## How to use
- Place snippets in `java.json` and `bat.json` (File > Preferences > User Snippets > Java / Batch).
- Trigger by typing the `prefix` then hitting `Tab`.
- Imports inside snippets are commented out; uncomment the ones you need.
- Tabstops: `${1:Type}` is the first cursor spot, `${2:name}` the second, `${0}` the final position.

## Java snippet table
| Prefix | Purpose | Key Notes |
| --- | --- | --- |
| `j-scan-setup` | Create a `Scanner` for `System.in` | Uncomment `Scanner` import; return a shared scanner. |
| `j-scan-int` | Safe `nextInt()` with newline consume | Call with shared `Scanner`; loops until int. |
| `j-scan-line` | Read a full line | Safe after numeric reads. |
| `j-io-read-lines` | Read file to `List<String>` | Uses `Files.readAllLines`; throws `IOException`. |
| `j-io-write-lines` | Write `List<String>` to file | Overwrites file; throws `IOException`. |
| `j-io-write-str` | Write `String` to file | Uses `Files.writeString`. |
| `j-io-scan-csv` | Simple CSV via `Scanner` | Skips header/# lines; returns `List<String[]>`. |
| `j-map-flip-m2s` | Map<K,V> ? Map<V,Set<K>> | Uses `computeIfAbsent`; good for grouping. |
| `j-map-flip-m2m` | One-to-one Map flip | Throws on duplicate values. |
| `j-map-freq-count` | Char frequency groups | Returns `Map<count, Set<char>>`; sorts chars. |
| `j-conv-str-prim` | Safe parse to primitives | Fallbacks on invalid input. |
| `j-conv-char-int` | `char` to code point | Cast to `int`. |
| `j-it-for` | Iterator loop template | Safe for removal while iterating. |
| `j-it-print` | Print iterable with iterator | Controlled separator output. |
| `j-it-remove` | Remove with predicate while iterating | Returns removed list. |
| `j-comp-lambda` | Comparator via `comparing` chain | Uses method refs for keys. |
| `j-comp-anon` | Anonymous comparator | Multi-field compare; replace getters. |
| `j-comp-chain` | Layered comparator logic | Flag ? score desc ? family ? name. |
| `j-comp-impl` | `Comparable` class template | Compare by key then name. |
| `j-date-parse` | Parse `LocalDate` with pattern | Default `dd/MM/yyyy`. |
| `j-date-diff` | Date difference | Uses `ChronoUnit` (DAYS by default). |
| `j-date-add` | Add days/months/years | Returns shifted `LocalDate`. |
| `j-str-join-stream` | Join strings with streams | `Collectors.joining(delim)`. |
| `j-str-join-loop` | Join strings manually | `StringBuilder` approach. |
| `j-hex-int2str` | int ? hex string | `Integer.toHexString`. |
| `j-hex-str2int` | hex string ? int | `Integer.parseInt(hex,16)`. |
| `j-arr-prim2ref` | `int[]` ? `Integer[]` | Stream boxing. |
| `j-arr2list` | Array ? List wrapper | Fixed-size; mirrors array changes. |
| `j-list2arr` | List ? array with ctor ref | Preserves runtime type. |
| `j-list-unmod` | Unmodifiable copy of list | Copies then wraps. |
| `j-list-filter-type` | Filter list by type | Uses `Class::isInstance`. |
| `j-time-hhmmss-diff` | HH:mm:ss diff | Returns zero-padded string. |
| `j-obj-eq-hash` | equals/hashCode/toString block | Uses `Objects`; keep fields in sync. |

## Batch snippet table
| Prefix | Purpose | Key Notes |
| --- | --- | --- |
| `bat-jc` | Compile single Java file | `javac Main.java`; pauses on error. |
| `bat-jc-all` | Compile all Java files | `javac *.java`. |
| `bat-jr` | Run main class | `java Main`. |
| `bat-jcr` | Compile then run | Stops on compilation error. |
| `bat-jclean` | Delete `.class` files | `del /q *.class`. |
