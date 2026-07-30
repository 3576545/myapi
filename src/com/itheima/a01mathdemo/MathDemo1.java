package com.itheima;

import java.util.Scanner;

import static java.lang.Math.sqrt;

public class MathDemo1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        boolean c = false;
        for (int i = (int) Math.sqrt(a); i < a; i++) {
            if(a % i == 0){
                c = true;
                break;
            }
        }
        if(!c){
            System.out.println("是质数");
        
    }

    }
}
