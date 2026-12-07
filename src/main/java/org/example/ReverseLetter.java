package org.example;

public class ReverseLetter {
    public String reverseLetters(String words) {
        if (words == null) {
            throw new NullPointerException("Значение не должно быть null");
        }

        char[] chars = words.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!Character.isLetter(chars[left])) {
                left++;
            } else if (!Character.isLetter(chars[right])) {
                right--;
            } else {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;
                left++;
                right--;
            }
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        ReverseLetter result = new ReverseLetter();
        System.out.println(result.reverseLetters("J@va the be$t!123"));
    }
}
