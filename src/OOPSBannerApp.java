/**
 * OOPSBannerApp UC8 - Render OOPS Banner using Map
 *
 * This use case stores banner character patterns in a Map
 * and renders the banner dynamically using nested loops.
 *
 * Output remains unchanged from previous use cases.
 *
 * @author Developer
 * @version 8.0
 */
import java.util.HashMap;
import java.util.Map;


public class OOPSBannerApp {

    public static void main(String[] args) {

        Map<Character, String[]> bannerMap = buildCharacterPatternMap();
        String message = "OOPS";

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {
                line.append(bannerMap.get(ch)[row]);
            }

            System.out.println(line);
        }
    }

    /**
     * Builds and returns a Map of characters
     * and their corresponding banner patterns.
     *
     * @return Map<Character, String[]>
     */
    private static Map<Character, String[]> buildCharacterPatternMap() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " ********  "
        });

        map.put('P', new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " ********  ",
                " *         ",
                " *         ",
                " *         "
        });

        map.put('S', new String[]{
                " ******** ",
                " *        ",
                " *        ",
                " ******** ",
                "        * ",
                "        * ",
                " ******** "
        });

        return map;
    }
}
