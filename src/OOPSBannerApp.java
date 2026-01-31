/**
 * OOPSBannerApp UC7 - Store Character Pattern in a Class
 *
 * This use case encapsulates banner character data
 * and its pattern inside an inner static class,
 * improving scalability and maintainability.
 *
 * Output remains unchanged from UC6.
 *
 * @author Developer
 * @version 7.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        CharacterPattern o = new CharacterPattern('O', new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " *      *  ",
                " ********  "
        });

        CharacterPattern p = new CharacterPattern('P', new String[]{
                " ********  ",
                " *      *  ",
                " *      *  ",
                " ********  ",
                " *         ",
                " *         ",
                " *         "
        });

        CharacterPattern s = new CharacterPattern('S', new String[]{
                " ******** ",
                " *        ",
                " *        ",
                " ******** ",
                "        * ",
                "        * ",
                " ******** "
        });

        CharacterPattern[] word = { o, o, p, s };

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (CharacterPattern cp : word) {
                line.append(cp.getPattern()[row]);
            }

            System.out.println(line);
        }
    }

    /**
     * Inner static class to encapsulate a character
     * and its banner pattern.
     */
    static class CharacterPattern {

        private final char character;
        private final String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }
}
