public class PasswordChecker {

    private int minLength;
    private int maxRepeats;
    private boolean isConfigured;

    public void setMinLength(int minLength) throws IllegalArgumentException {
        if (minLength <= 0) {
            throw new IllegalArgumentException("Недопустимое значение (отрицательное число или 0)");
        }
        this.minLength = minLength;
        isConfigured = true;
    }

    public void setMaxRepeats(int maxRepeats) throws IllegalArgumentException {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException("Недопустимое значение (отрицательное число или 0)");
        }
        this.maxRepeats = maxRepeats;
        isConfigured = true;
    }

    public boolean verify(String password) throws IllegalStateException {
        if (!isConfigured) {
            throw new IllegalStateException("Не все настройки пароля выставлены!");
        } else {
            char[] chars = password.toCharArray();
            int count = 0;
            for (int i = 0; i < chars.length - 1; i++) {
                if (chars[i + 1] == chars[i]) {
                    count++;
                }
            }
            return count < maxRepeats && password.length() >= minLength;
        }
    }
}



