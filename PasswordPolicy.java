package common;

public final class PasswordPolicy {
    private PasswordPolicy() {}

    // Enforce strong password rules
    public static void ensureStrong(String plain) {
        if (plain == null) throw new IllegalArgumentException("Password required.");
        if (plain.length() < 8) throw new IllegalArgumentException("Password must be at least 8 characters.");
        if (!plain.chars().anyMatch(Character::isUpperCase)) throw new IllegalArgumentException("Password must contain at least 1 uppercase letter.");
        if (!plain.chars().anyMatch(Character::isLowerCase)) throw new IllegalArgumentException("Password must contain at least 1 lowercase letter.");
        if (!plain.chars().anyMatch(Character::isDigit)) throw new IllegalArgumentException("Password must contain at least 1 digit.");
        if (!plain.matches(".*[^A-Za-z0-9].*")) throw new IllegalArgumentException("Password must contain at least 1 special character.");
        if (plain.contains(" ")) throw new IllegalArgumentException("Password must not contain spaces.");
    }

    // Banner text shown before password input
    public static String banner() {
        return """
Password rules:
    - At least 8 characters
    - At least 1 uppercase letter
    - At least 1 lowercase letter
    - At least 1 digit
    - At least 1 special character
    - No spaces allowed
""";
    }
}
