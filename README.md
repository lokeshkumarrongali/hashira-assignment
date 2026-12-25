# Secret Sharing — Java Programming Assignment

A Java solution that parses encoded polynomial points from JSON test cases and computes candidate constant terms using Lagrange interpolation at zero.

## Approach

- Read the point count threshold `k` and convert base-encoded values using `BigInteger`
- Build combinations of `k` points
- Interpolate at x = 0 for each combination
- Return the most frequently computed value

## Run

```sh
git clone https://github.com/lokeshkumarrongali/hashira-assignment.git
cd hashira-assignment
cd SecretSharing/src
javac -cp '.:../lib/json-20210307.jar' Main.java
java -cp '.:../lib/json-20210307.jar' Main
```

For Windows classpaths, replace `:` with `;`. The program reads the two JSON files in the parent directory.

## Files

- `SecretSharing/src/Main.java` — solution
- `SecretSharing/testcase1.json`, `SecretSharing/testcase2.json` — input cases
- `SecretSharing/lib/` — bundled JSON dependency

## Limitations

An assignment solution rather than a cryptography library. It uses integer division during interpolation and enumerates combinations, so correctness and performance depend on input assumptions. The earlier README recorded outputs of `2` and `79836264049850` for its two test cases; verify independently when running.
