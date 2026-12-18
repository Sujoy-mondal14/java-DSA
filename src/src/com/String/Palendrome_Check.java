package com.String;

public class Palendrome_Check {

   static boolean isPalendrome(String str){
        str = str.toLowerCase();

        for (int i = 0; i <= str.length()/2; i++) {
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    static void main() {
        String str = "abccba";

        System.out.println(isPalendrome(str));
    }
}
