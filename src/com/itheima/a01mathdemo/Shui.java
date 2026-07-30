package com.itheima;

public class Shui {
    static void main() {
        int count = 0;
        int sum = 0;
        for (int i = 100; i < 999; i++) {
            count = weishu(i);
            int zo = i;
            int z = 0;
            for (int i1 = 0; i1 < count; i1++) {
                int ge = zo % 10;
                z += Math.pow(ge,count);
                zo = zo / 10;
            }
            if(z == i){
                System.out.println(z);
            }
        }
    }
    public static int weishu(int number){

        int count = 0;
        while(number!=0){
            number = number/10;
            count++;
        }
        return count;
    }

}
