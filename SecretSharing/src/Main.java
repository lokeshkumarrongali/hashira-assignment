import java.io.*;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import org.json.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Filenames of the test cases
     String[] filenames = {"../testcase1.json", "../testcase2.json"};

        for (String filename : filenames) {
            JSONObject obj = new JSONObject(new String(Files.readAllBytes(Paths.get(filename))));
            BigInteger secret = findConstantTerm(obj);
            System.out.println(secret);
        }
    }

    static BigInteger findConstantTerm(JSONObject obj) {
        JSONObject keysObj = obj.getJSONObject("keys");
        int k = keysObj.getInt("k"); // required number of points

        // Parse points
        List<Point> points = new ArrayList<>();
        for (String key : obj.keySet()) {
            if (key.equals("keys")) continue;
            JSONObject pt = obj.getJSONObject(key);
            int x = Integer.parseInt(key);
            int base = Integer.parseInt(pt.getString("base"));
            String valStr = pt.getString("value").toLowerCase();
            BigInteger y = new BigInteger(valStr, base);
            points.add(new Point(BigInteger.valueOf(x), y));
        }

        List<List<Point>> kCombos = combinations(points, k);

        // Frequency map of possible secrets
        HashMap<BigInteger, Integer> frequency = new HashMap<>();

        for (List<Point> combo : kCombos) {
            BigInteger secret = lagrangeAtZero(combo);
            frequency.put(secret, frequency.getOrDefault(secret, 0) + 1);
        }
        // Pick the most frequent secret
        return frequency.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get().getKey();
    }

    static class Point {
        BigInteger x, y;
        Point(BigInteger x, BigInteger y) { this.x = x; this.y = y; }
    }

    static List<List<Point>> combinations(List<Point> points, int k) {
        List<List<Point>> result = new ArrayList<>();
        combHelper(points, k, 0, new ArrayList<>(), result);
        return result;
    }

    static void combHelper(List<Point> arr, int k, int idx, List<Point> acc, List<List<Point>> result) {
        if (acc.size() == k) {
            result.add(new ArrayList<>(acc));
            return;
        }
        for (int i = idx; i <= arr.size() - (k - acc.size()); i++) {
            acc.add(arr.get(i));
            combHelper(arr, k, i + 1, acc, result);
            acc.remove(acc.size() - 1);
        }
    }

    // Lagrange interpolation at x=0
    static BigInteger lagrangeAtZero(List<Point> pts) {
        int k = pts.size();
        BigInteger result = BigInteger.ZERO;
        for (int i = 0; i < k; i++) {
            BigInteger xi = pts.get(i).x, yi = pts.get(i).y;
            BigInteger num = BigInteger.ONE, den = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;
                BigInteger xj = pts.get(j).x;
                num = num.multiply(xj.negate());
                den = den.multiply(xi.subtract(xj));
            }
            BigInteger term = yi.multiply(num).divide(den);
            result = result.add(term);
        }
        return result;
    }
}
