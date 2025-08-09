package ca.centennial.comp228.lab6;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Generates unique lotto numbers using SecureRandom.
 */
public class LottoGenerator {
    private final SecureRandom rng = new SecureRandom();

    /**
     * Generate a sorted list of unique integers in [min, max], inclusive.
     *
     * @param count how many numbers to generate
     * @param min   minimum value (inclusive)
     * @param max   maximum value (inclusive)
     * @return sorted list of unique integers
     * @throws IllegalArgumentException if the request is impossible
     */
    public List<Integer> generateUnique(int count, int min, int max) {
        if (min > max) throw new IllegalArgumentException("min > max");
        int range = (max - min + 1);
        if (count < 1 || count > range) {
            throw new IllegalArgumentException("count must be between 1 and " + range);
        }

        Set<Integer> picked = new HashSet<>();
        while (picked.size() < count) {
            int n = rng.nextInt(range) + min; // [min, max]
            picked.add(n);
        }

        List<Integer> result = new ArrayList<>(picked);
        Collections.sort(result);
        return result;
    }

    /** Convenience method for Lab6: 6 numbers in [0,100]. */
    public List<Integer> generateDefault() {
        return generateUnique(6, 0, 100);
    }
}
