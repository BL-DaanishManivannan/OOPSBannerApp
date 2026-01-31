/**
 * OOPSBannerApp UC3 - Render OOPS Banner using String.join()
 *
 * This use case refactors UC2 by replacing string concatenation
 * with String.join() for better memory efficiency and readability.
 *
 * Output remains unchanged from UC2.
 *
 * @author Developer
 * @version 3.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println(String.join(" " ," * * * * * ", " * * * * * ", " * * * *   " , " * * * * *   "));
        System.out.println(String.join(" " ," *       * ", " *       * ", " *       * " , " *           "));
        System.out.println(String.join(" " ," *       * ", " *       * ", " *       * " , " *           "));
        System.out.println(String.join(" " ," *       * ", " *       * ", " * * * *   " , " * * * * *   "));
        System.out.println(String.join(" " ," *       * ", " *       * ", " *         " , "         *   "));
        System.out.println(String.join(" " ," *       * ", " *       * ", " *         " , "         *   "));
        System.out.println(String.join(" " ," * * * * * ", " * * * * * ", " *         " , " * * * * *   "));
    }
}
