import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        // Leandro Ivan Ferreira -> 12/03/26

        /**
         * **
         * 		* Number of substrings having an equal number of lowercase and uppercase letters
         * 		*
         * 		Given string S consists of lowercase and uppercase letters, the task is to find the number of substrings
         * 		having an equal number of lowercase and uppercase letters.
         *
         *
         * 		Examples:
         * 		Input: S = “gEEk”
         * 		Output: 3
         * 		Explanation:
         * 		The following are the substrings having an equal number of lowercase and uppercase letters:
         * 		“gE”
         * 		“gEEk”
         * 		“Ek”
         * 		Therefore, the total count of substrings is 3.
         *
         *
         * 		Input: S = “WomensDAY”
         * 		Output: 4
         * 		Wo
         * 		sD
         * 		nsDA
         * 		ensDAY
         *
         * 	    diego.martinez@tallertechnologies.net
         */

        printSubString("gEEk");
        printSubString("WomensDAY");

    }

    static void printSubString(String source) {

        List<String> result = new ArrayList<>();

        for (int i = 0; i < source.length(); i++) {
            int upper = 0;
            int lower = 0;

            for (int j = i; j < source.length(); j++) {
                if (Character.isUpperCase(source.charAt(j))) {
                    upper++;
                } else {
                    lower++;
                }

                if (upper == lower) {
                    result.add(source.substring(i, j + 1));
                }
            }

        }

        result.forEach(System.out::println);
        System.out.println("\n");
    }

}
