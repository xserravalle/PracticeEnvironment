// WARMUP 2 -- FIRST UNIQUE SKU
// RETURN THE FIRST STRING IN skus WHOSE TOTAL COUNT ACROSS THE ARRAY IS 1. IGNORE NULL OR EMPTY ENTRIES WHEN COUNTING
// OR RETURNING. IF skus IS NULL, EMPTY, OR EVERY VALID SKU APPEARS MORE THAN ONCE, RETURN NULL.

// FIRST PASS ON THIS, I HAD TO RELY ON YESTERDAY'S WORK WITH getOrDefault IN ORDER TO REMEMBER THE LOGIC AND TO WORK
// IT IN TO MY PASSES.. BUT DESPITE THIS NOT BEING OFF THE TOP OF MY HEAD NECESSARILY, I STILL HAD TO TWEAK SOME DETAILS
// IN ORDER TO GET IT ROUGHED IN TO EXECUTE CORRECTLY. WITH THAT SAID, THE PROBLEM I WAS RUNNING INTO IS THAT WITH
// test2, SKU-7 WASN'T BEING PICKED UP AS UNIQUE. INITIALLY, I THOUGHT THIS WAS BECAUSE IT WASN'T TRAVERSING FULLY
// THROUGH THE ARRAY ON THE 2ND PASS. SO, AFTER RUNNING MY FIRST ATTEMPT PAST GEMINI, I LEARNED THAT I NEED TO
// HAVE A GUARDRAIL IN THE FIRST PASS TO SKIP OVER null AND EMPTY INSTANCES. ADDITIONALLY, I NEEDED A BETTER GUARD
// CONDITION IN THE 2ND PASS TO RETURN THE VALID CONDITION. AFTER THOSE TWEAKS, IT RUNS PERFECTLY. STILL NEED TO IMPROVE
// SO THAT I CAN RUN THIS STUFF OFF THE TOP OF MY HEAD, BUT I'M GETTING THE UNDERSTANDING DOWN. -- PTH 12/15

import java.util.HashMap;
import java.util.Map;

public class Warmup2_121526 {
    public static String findFirstUniqueSku(String[] skus) {
        if (skus == null || skus.length == 0) {
            return null;
        }

        Map<String, Integer> frequency = new HashMap<>();
        for (String sku : skus) {
            if (sku == null || sku.isEmpty()) {
                continue;
            }
            frequency.put(sku, frequency.getOrDefault(sku, 0) + 1);
        }

        for (int i = 0;i < skus.length;i++) {
            String current = skus[i];
            if (current != null && !current.isEmpty() && frequency.get(skus[i]) == 1) {
                return skus[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println("Test1: SKU-9, SKU-2, SKU-9, SKU-4, SKU-2: ");
        String[] test1 = {"SKU-9", "SKU-2", "SKU-9", "SKU-4", "SKU-2"};
        System.out.println("Unique SKUs found in Test1: " + findFirstUniqueSku(test1));

        System.out.println("Test2: SKU-1, null, \"\", SKU-1, SKU-7");
        String[] test2 = {"SKU-1", null, "", "SKU-1", "SKU-7"};
        System.out.println("Unique SKUs found in Test2: " + findFirstUniqueSku(test2));

        System.out.println("Test3: SKU-1, SKU-1");
        String[] test3 = {"SKU-1", "SKU-1"};
        System.out.println("Unique SKUs found in Test3: " + findFirstUniqueSku(test3));

        System.out.println("Test4: null");
        String[] test4 = {null};
        System.out.println("Unique SKUs found in Test4: " + findFirstUniqueSku(test4));
    }
}
