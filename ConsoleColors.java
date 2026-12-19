public final class ConsoleColors {
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[96m";
    public static final String PURPLE = "\u001B[95m";
    public static final String GREEN = "\u001B[92m";
    public static final String YELLOW = "\u001B[93m";
    public static final String RED = "\u001B[91m";
    public static final String BLUE = "\u001B[94m";
    public static final String DIM = "\u001B[90m";
    public static final String GOLD = "\u001B[38;5;220m";
    private static String activeTheme = "default";
    private ConsoleColors() { }
    public static void setTheme(String theme) { activeTheme = theme == null ? "default" : theme.toLowerCase(); }
    public static String paint(String color, String message) {
        String selected = color;
        if ("cyan".equals(activeTheme)) {
            if (CYAN.equals(color)) selected = BLUE;
            else if (PURPLE.equals(color)) selected = CYAN;
        } else if ("purple".equals(activeTheme)) {
            if (CYAN.equals(color)) selected = PURPLE;
            else if (GREEN.equals(color)) selected = BLUE;
        } else if ("gold".equals(activeTheme)) {
            if (CYAN.equals(color)) selected = GOLD;
            else if (PURPLE.equals(color)) selected = YELLOW;
        }
        return selected + message + RESET;
    }
    public static void error(String message) { System.out.println(paint(RED, message)); }
    public static void prompt(String message) { System.out.print(paint(PURPLE, message)); }
}
