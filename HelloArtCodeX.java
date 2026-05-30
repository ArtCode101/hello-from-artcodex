public class HelloArtCodeX {

    private static final int ROWS = 5;
    private static final String RST  = "[0m";

    public static void main(String[] args) {
        System.out.println();
        render("HELLO FROM", trueColor(112, 128, 144));
        System.out.println();
        renderGradient("ARTCODEX",
            new int[]{255, 60, 110},   // แดงออกชมพู (pink-red)
            new int[]{90,  30, 240}    // ม่วงออกน้ำเงิน (blue-purple)
        );
        System.out.println();
    }

    static void render(String text, String color) {
        for (int row = 0; row < ROWS; row++) {
            var sb = new StringBuilder(color);
            for (char c : text.toCharArray()) {
                sb.append(art(c)[row]).append(" ");
            }
            System.out.println(sb.append(RST));
        }
    }

    static void renderGradient(String text, int[] from, int[] to) {
        var chars = text.toCharArray();
        var arts  = new String[chars.length][];
        for (int i = 0; i < chars.length; i++) arts[i] = art(chars[i]);

        // total visual columns (last char has no trailing space)
        int totalCols = 0;
        for (var a : arts) totalCols += a[0].length() + 1;
        totalCols--; // remove the final trailing space

        for (int row = 0; row < ROWS; row++) {
            var sb  = new StringBuilder();
            int col = 0;
            for (int ci = 0; ci < arts.length; ci++) {
                String rowStr = arts[ci][row];
                for (int j = 0; j < rowStr.length(); j++) {
                    double t = (double) col / (totalCols - 1);
                    sb.append(trueColor(lerp(from[0], to[0], t),
                                        lerp(from[1], to[1], t),
                                        lerp(from[2], to[2], t)));
                    sb.append(rowStr.charAt(j));
                    col++;
                }
                if (ci < arts.length - 1) { sb.append(' '); col++; }
            }
            System.out.println(sb.append(RST));
        }
    }

    static String trueColor(int r, int g, int b) {
        return "[1;38;2;" + r + ";" + g + ";" + b + "m";
    }

    static int lerp(int a, int b, double t) {
        return (int) Math.round(a + (b - a) * t);
    }

    static String[] art(char c) {
        return switch (c) {
            case 'H' -> new String[]{
                "██   ██",
                "██   ██",
                "███████",
                "██   ██",
                "██   ██"
            };
            case 'E' -> new String[]{
                "███████",
                "██     ",
                "█████  ",
                "██     ",
                "███████"
            };
            case 'L' -> new String[]{
                "██     ",
                "██     ",
                "██     ",
                "██     ",
                "███████"
            };
            case 'O' -> new String[]{
                " █████ ",
                "██   ██",
                "██   ██",
                "██   ██",
                " █████ "
            };
            case 'F' -> new String[]{
                "███████",
                "██     ",
                "█████  ",
                "██     ",
                "██     "
            };
            case 'R' -> new String[]{
                "██████ ",
                "██   ██",
                "██████ ",
                "██ ██  ",
                "██   ██"
            };
            case 'M' -> new String[]{
                "██   ██",
                "███ ███",
                "██ █ ██",
                "██   ██",
                "██   ██"
            };
            case 'A' -> new String[]{
                "  ███  ",
                " ██ ██ ",
                "███████",
                "██   ██",
                "██   ██"
            };
            case 'T' -> new String[]{
                "███████",
                "   ██  ",
                "   ██  ",
                "   ██  ",
                "   ██  "
            };
            case 'C' -> new String[]{
                " █████ ",
                "██     ",
                "██     ",
                "██     ",
                " █████ "
            };
            case 'D' -> new String[]{
                "██████ ",
                "██   ██",
                "██   ██",
                "██   ██",
                "██████ "
            };
            case 'X' -> new String[]{
                "██   ██",
                " ██ ██ ",
                "  ███  ",
                " ██ ██ ",
                "██   ██"
            };
            default -> new String[]{"   ", "   ", "   ", "   ", "   "};
        };
    }
}
