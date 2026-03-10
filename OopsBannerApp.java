import java.util.HashMap;
import java.util.Map;

public class OopsBannerApp {
    public static Map<Character, String[]> getCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
            "  ******    ",
            " *      *   ",
            "*        *  ",
            "*        *  ",
            "*        *  ",
            " *      *   ",
            "  ******    "
        });

        patternMap.put('P', new String[]{
            "******    ",
            "*     *   ",
            "*     *   ",
            "******    ",
            "*         ",
            "*         ",
            "*         "
        });

        patternMap.put('S', new String[]{
            "  ******   ",
            " *         ",
            " *         ",
            "  ******   ",
            "        *  ",
            "        *  ",
            "  ******   "
        });

        return patternMap;
    }
    public static void printBanner(String word, Map<Character, String[]> patterns) {

        int height = 7;

        for (int i = 0; i < height; i++) {

            for (char c : word.toCharArray()) {
                String[] pattern = patterns.get(c);
                System.out.print(pattern[i] + "  ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = getCharacterPatterns();

        String bannerWord = "OOPS";

        printBanner(bannerWord, patternMap);
    }
}