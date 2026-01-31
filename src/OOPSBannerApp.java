/**
 * OOPSBannerApp UC4 - Render OOPS Banner using String Array and Loop
 *
 * This use case stores all banner lines in a String array
 * and uses a loop to print them, improving modularity and readability.
 *
 * Output remains unchanged from UC3.
 *
 * @author Developer
 * @version 4.0
 */
public class OOPSBannerApp {
    public static void main(String[] args) {
        String[] BannerLines = new String[7];

        BannerLines[0] =String.join(" " ," * * * * * ", " * * * * * ", " * * * *   " , " * * * * *   ");
        BannerLines[1] =String.join(" " ," *       * ", " *       * ", " *       * " , " *           ");
        BannerLines[2] =String.join(" " ," *       * ", " *       * ", " *       * " , " *           ");
        BannerLines[3] =String.join(" " ," *       * ", " *       * ", " * * * *   " , " * * * * *   ");
        BannerLines[4] =String.join(" " ," *       * ", " *       * ", " *         " , "         *   ");
        BannerLines[5] =String.join(" " ," *       * ", " *       * ", " *         " , "         *   ");
        BannerLines[6] =String.join(" " ," * * * * * ", " * * * * * ", " *         " , " * * * * *   ");

        for (String Line : BannerLines) {
            System.out.println(Line);
        }
    }
}