package com.Jingyao.genericitydemo;

import java.util.ArrayList;


public class GenerateDemo01 {
    public static void main(String[] args) {
        //泛型,贴标签确保单一数据类型
        ArrayList<String> list = new ArrayList<>();
        list.add("list");
        list.add("java");


        for(String s: list){
            System.out.println(s);
        }
    }

}
