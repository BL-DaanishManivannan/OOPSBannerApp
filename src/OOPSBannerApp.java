/**
 * OOPSBannerApp UC6 - Refactor Banner Logic into Functions
 *
 * This use case refactors UC5 by extracting character
 * banner patterns into reusable static methods,
 * following the DRY principle.
 *
 * Output remains unchanged.
 *
 * @author Developer
 * @version 6.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] o1 = getOPattern();
        String[] o2 = getOPattern();
        String[] p  = getPPattern();
        String[] s  = getSPattern();

        String[] bannerLines = new String[7];

        for (int i = 0; i < 7; i++) {
            bannerLines[i] = String.join("",
                    o1[i], o2[i], p[i], s[i]);
        }

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }

    // Helper method for letter O
    private static String[] getOPattern() {
        return new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " ********  "
        };
    }

    // Helper method for letter P
    private static String[] getPPattern() {
        return new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " ********  ",
                " *         ",
                " *         ",
                " *         "
        };
    }

    // Helper method for letter S
    private static String[] getSPattern() {
        return new String[]{
                " ******** ",
                " *        ",
                " *        ",
                " ******** ",
                "        * ",
                "        * ",
                " ******** "
        };
    }
}
