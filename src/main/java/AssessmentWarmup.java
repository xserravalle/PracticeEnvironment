import java.util.Arrays;
import java.util.ArrayList;

public class AssessmentWarmup {
    public static void main(String[] args) {
        int[] numbers = {0, 1, 2, 3, 3, 3, 4, 5, 6};

        for(int i=0; i<numbers.length;i++) {
            System.out.println(numbers[i]);
        }

        ArrayList<Integer> alNumbers = new ArrayList<>();

        alNumbers.add(1);
        alNumbers.add(2);
        alNumbers.add(3);
        alNumbers.add(4);
        alNumbers.add(5);

        System.out.println(alNumbers);

        int testNum = 3;

        for(int i=0;i<alNumbers.size();i++) {
            int compare = alNumbers.get(i);
            if (testNum == compare) {
                alNumbers.remove(i);
            }
        }

        System.out.println(alNumbers);
    }

}
