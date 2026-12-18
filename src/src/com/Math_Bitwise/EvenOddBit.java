package com.Math_Bitwise;

public class EvenOddBit {
    public static void main(String[] args) {
        System.out.println(isOdd(60));
    }
    public static boolean isOdd(int n){
        return (n & 1) == 1;
    }
}
