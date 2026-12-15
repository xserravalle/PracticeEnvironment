// WARMUP 2 - FIRST UNIQUE CHARACTER
// YOU'RE PROCESSING A BATCH OF WAREHOUSE SKU / TICKET CODES (ALL LOWERCASE ASCII LETTERS a-z. GIVEN A STRING CODE,
// RETURN THE INDEX OF THE FIRST NON-REPEATING CHARACTER (A CHARACTER THAT APPEARS ONLY ONCE IN THE ENTIRE STRING).
// IF EVERY CHARACTER REPEATS, RETURN -1.

// NOTE -- FIRST PASS ON THIS ONE, I HAD TRIED TO SET UP A CHARACTER ARRAY BY USING arrayName.toCharArray() AND THEN
// POPULATED INTO A HASHMAP. I THEN SET UP ANOTHER FOR LOOP TO EVALUATE A BOOLEAN CONDITION THAT DETERMINED WHETHER
// THE COMPARED VALUE OF THE CHARACTER ARRAY WAS FOUND IN THE HASHMAP. I KEPT GETTING -1 RETURNED, MEANING IT WAS
// EVALUATING THROUGH BOTH OF MY LOOP CONDITIONS, BUT NOT EVER PICKING UP THE UNIQUE VALUE. I HAD IT SET UP INCORRECTLY.
// ALSO, I DID NOT KNOW OF THE EXISTENCE OF getOrDefault OR HOW TO USE IT, NOR HOW TO EFFECTIVELY AND CORRECTLY EVALUATE
// HASH MAP FOR KEY VALUE PAIRS. THIS RESULT BELOW IS CLEAN, AND HOPEFULLY I'LL REMEMBER getOrDefault MOVING FORWARD.
// 12/14 PTH

import java.util.HashMap;
import java.util.Map;

public class Warmup2_121426 {
    public static int firstUniqueCharIndex(String code) {
        if (code == null || code.isEmpty()) {
            return -1;
        }

        Map<Character, Integer> freq = new HashMap<>();
        char[] charArray = code.toCharArray();

        for (char ch : charArray) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i<charArray.length; i++) {
            if (freq.get(charArray[i]) == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String test1 = "aabbccd";
        System.out.println("Testing string aabbccd: " + firstUniqueCharIndex(test1));

        String test2 = "kkiittyccaattss";
        System.out.println("Testing string kkiittyccaattss: " + firstUniqueCharIndex(test2));
    }
}
