import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

public class Warmup121426 {
    // WARMUP 1 - WAREHOUSE BIN PAIRING
    // YOU ARE AUDITING A BIN OF LOOSE ELECTRONIC COMPONENTS WHERE EACH COMPONENT IS LABELED WITH AN INTEGER PART ID.
    // A VALID KIT REQUIRES TWO COMPONENTS WITH THE EXACT SAME PART ID.
    // GIVEN AN INTEGER n REPRESENTING THE TOTAL NUMBER OF COMPONENTS IN THE BIN AND A List<Integer> (or int[]) parts
    // CONTAINING THE PART ID OF EACH COMPONENT, RETURN THE MAXIMUM NUMBER OF COMPLETE PAIRS THAT CAN BE FORMED.
    // ANY LEFTOVER UNPAIRED COMPONENTS CANNOT BE USED.

    // NOTE -- FIRST PASS ON THIS WAS ME TRYING TO JAM IN A COUPLE OF NESTED LOOPS, WHICH WOULD HAVE FAILED THE
    // HACKERRANK ASSESSMENT FOR n^2 TIME COMPLEXITY. WAS WORKING WITH THIS TRYING TO NAIL IT INTO AN ARRAY.. BEST
    // BET IS TO RUN A HashSet COMPARISON. GOOD NOTE TO KEEP IN MIND AS I RAMP UP TO THURSDAY.
    public static int countPairs(int n, int[] parts) {
        if (parts == null || parts.length < 2) {
            return 0;
        }

        Set<Integer> unmatched = new HashSet<>();
        int pairs = 0;

        for (int part : parts) {
            if (unmatched.contains(part)) {
                pairs++;
                unmatched.remove(part);
            } else {
                unmatched.add(part);
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println("Test case for happy case");
        int test1n = 9;
        int[] test1 = {10, 20, 20, 10, 10, 30, 50, 10, 20};
        System.out.println("Number of pairs in test1: " + countPairs(test1n, test1));

        System.out.println("Test case for a leftover");
        int test2n = 3;
        int[] test2 = {10, 10, 10};
        System.out.println("Number of pairs in test2: " + countPairs(test2n, test2));

        System.out.println("Edge case for null/empty structure");
        int test3n = 0;
        int[] test3 = {};
        System.out.println("Number of pairs in test3: " + countPairs(test3n, test3));
    }
}
