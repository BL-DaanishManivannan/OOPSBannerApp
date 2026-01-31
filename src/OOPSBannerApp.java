/**
 * OOPSBannerApp UC5 - Render OOPS Banner using Inline Array Initialization
 *
 * This use case combines array declaration and initialization
 * using String.join(), reducing code verbosity while keeping
 * the same banner output.
 *
 * @author Developer
 * @version 5.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {
        String[] BannerLines = {

                String.join(" ", " * * * * * ", " * * * * * ", " * * * *   ", " * * * * *   "),
                String.join(" ", " *       * ", " *       * ", " *       * ", " *           "),
                String.join(" ", " *       * ", " *       * ", " *       * ", " *           "),
                String.join(" ", " *       * ", " *       * ", " * * * *   ", " * * * * *   "),
                String.join(" ", " *       * ", " *       * ", " *         ", "         *   "),
                String.join(" ", " *       * ", " *       * ", " *         ", "         *   "),
                String.join(" ", " * * * * * ", " * * * * * ", " *         ", " * * * * *   "),
        };
        for (String Line : BannerLines) {
            System.out.println(Line);
        }
    }
}