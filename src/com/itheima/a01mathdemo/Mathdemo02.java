package com.itheima;

public class Mathdemo02 {
    static void main() {
        int count = 0;
        for (int i = 1000; i < 99999; i++) {
            count = weishu(i);
            int z = i;
            int sum = 0;
            for (int i1 = 0; i1 < count; i1++) {
                int ge = z % 10;
                sum += Math.pow(ge,count);
                z = z / 10;
            }
            if(sum == i){
                System.out.println(sum);
            }
        }
    }
    public static int weishu(int number){
        int count = 0;
        while(number != 0){
            number = number / 10;
            count++;
        }
        return count;
    }
}
