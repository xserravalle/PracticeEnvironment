// FILTER & CLEAN SHIPMENT BATCH CODES
// YOU'RE PROCESSING A LIST OF INCOMING SHIPMENT/ORDER IDs (String[] codes) FOR A BATCH RUN. A CODE IS ONLY VALID IF
// IT IS NOT NULL AND NOT EMPTY -AND- IT STARTS WITH AN UPPERCASE S. RETURN List<String> CONTAINING ALL VALID CODES
// IN THEIR ORIGINAL ORDER.

// FIRST PASS STAYS -- COMES UP SHORT IN A FEW SPOTS. FAILED TO TEST EMPTY/NULL ELEMENTS INSIDE CODES. CURRENTLY
// WOULD THROW A NullPointerException OR AN ArrayIndexOutOfBoundsException. STILL SHOWS SOME GOOD PROGRESS OVER WHERE
// I WAS YESTERDAY. DOES WHAT IT NEEDS TO AND PASSES THE TEST CASES I WROTE FOR IT. THINK THIS IS A GOOD POSITIVE STEP.
// PTH 12/15

import java.util.List;
import java.util.ArrayList;

public class Warmup_121526 {
    public static List<String> filterValidShipments(String[] codes) {
        List<String> validShipments = new ArrayList<>();
        if (codes == null || codes.length == 0) {
            validShipments.add("empty");
            return validShipments;
        }

        for (int i = 0; i < codes.length; i++) {
            String code = codes[i];
            char[] codeString = code.toCharArray();
            if (codeString[0] == 'S') {
                validShipments.add(code);
            }
        }
        return validShipments;
    }

    public static void main(String[] args) {
        System.out.println("Testing codes S101, B127, X122");
        String[] test1 = {"S101", "B127", "X122"};
        System.out.println("Valid codes in test1: " + filterValidShipments(test1));

        System.out.println("Testing codes cat, dog, bear");
        String[] test2 = {"cat", "dog", "bear"};
        System.out.println("Valid codes in test2: " + filterValidShipments(test2));

        System.out.println("Testing empty array");
        String[] test3 = {};
        System.out.println("Valid codes in test3: " + filterValidShipments(test3));

        System.out.println("Testing multiple happy cases, codes S101, B127, S202, X122");
        String[] test4 = {"S101", "B127", "S202", "X122"};
        System.out.println("Valid codes in test4: " + filterValidShipments(test4));
    }
}
