package com.JIngyao.ArrayLisydemo;

import java.util.ArrayList;

public class test01
{
    public static void main(String[] args) {

        ArrayList<String> list01 = new ArrayList<>();
        //添加
        list01.add("a");
        list01.add("b");
        list01.add("c");
        list01.add("d");
        System.out.println(list01);
        System.out.println("=================================");
        //查看数据
        System.out.println(list01.get(2));
        System.out.println("=================================");
        //遍历
        for(int i=0;i<list01.size();i++){
            System.out.println(list01.get(i));
        }
        System.out.println("=================================");
        //修改
        list01.remove(2);
        System.out.println(list01);
        list01.remove("a");
        System.out.println(list01);
        System.out.println("=================================");

    }
}
