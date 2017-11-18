# Tries in Java

A trie stores each distinct prefix once. Inserting `apple` and `apply` builds a shared path for `appl`, with separate branches for `e` and `y`. At that point `startsWith("app")` is true and `contains("app")` is false. Inserting `app` marks the existing node as a complete word and preserves both longer words.

Lookup is case-sensitive and follows Java UTF-16 code units, matching String equality and prefix semantics. Duplicate inserts are idempotent. The empty string can be stored as a word at the root. An empty prefix matches if the trie contains at least one word.

## Big O complexity

Let L be the input string length. Each step follows one edge through a hash map.

| Operation | Expected time | Extra space |
| --- | --- | --- |
| Insert | O(L + 1) amortized | O(L + 1) new storage in the worst case |
| Exact-word lookup | O(L + 1) | O(1) |
| Prefix lookup | O(L + 1) | O(1) |

The trie occupies O(P + 1) space for P distinct nonempty prefixes. The extra node is the root.

## Run

```sh
javac Trie.java
java Trie
```

Expected output

```text
true
false
true
true
```
