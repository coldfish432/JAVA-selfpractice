package com.JIngyao.stringdemo;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        //创建字符串对象
        //以“”创建的字符串对象存储在常量池中，同一对象只存在一个
        //以new创建的字符串对象，每new一次都会产生一个新的字符串对象放在堆内存中
        String str1 = "Hello";
        System.out.println(str1);
        System.out.println(str1.length());

        char[] chars1 = {'H', 'e', 'l', 'l', 'o'};
        String str2 = new String(chars1);
        System.out.println(str2);

        byte[] bytes = {97, 98, 99, 24};
        String str3 = new String(bytes);
        System.out.println(str3);

        //方法
        String true_LoginName = "admin";
        System.out.println("输入用户名：");
        Scanner sc = new Scanner(System.in);
        String LoginName = sc.next();
        //字符串内容比较用equals，不能用==，==默认比较地址，相同内容的字符串地址可能不同
        if (LoginName.equals(true_LoginName)) {
            System.out.println("登录成功");
        }else {
            System.out.println("登陆失败");
        }
        System.out.println("========================================");

    }
}
