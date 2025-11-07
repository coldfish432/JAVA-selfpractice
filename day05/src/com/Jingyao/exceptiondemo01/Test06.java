package com.Jingyao.exceptiondemo01;

import java.util.Scanner;
//异常处理方式二：最外层捕获异常后尝试恢复异常
public class Test06 {
    public static void main(String[] args) {

        while (true) {
            try {
                double price = userInputPrice();
                System.out.println("用户输入价格" + price);
                break;
            }catch (Exception e){
                e.printStackTrace();
                System.out.println("输入合法价格！");
            }
        }


    }

    public static double userInputPrice(){
        Scanner sc = new Scanner(System.in);
        System.out.println("输入价格：");
        double price = sc.nextDouble();
        return price;
    }
}
