package org.example;

public class ReverseLetter {
    public static void main(String[] args) {
        String words = "J@va the be$t!123";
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
        System.out.println(new String(chars));
    }
}
