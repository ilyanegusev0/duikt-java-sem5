package util;

public enum Color {

    RESET("\u001B[0m"),

    BOLD("\u001B[1m"),

    RED("\u001B[31m"),
    GREEN("\u001B[32m"),
    YELLOW("\u001B[33m"),
    CYAN("\u001B[36m"),
    GRAY("\u001B[90m");

    private final String code;

    Color(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}