package com.Jingyao.ListDemo;

import java.util.ArrayList;
import java.util.List;

public class ListDemo01 {
    public static void main(String[] args) {
        //list集合有序，可重复，有索引
        List<String> list = new ArrayList<>();
        list.add("java");
        //list独有功能（相较于Collection集合）
        //在指定位置添加元素
        list.add(1, "python");
        System.out.println(list);
        //修改元素
        list.set(0, "c++");
        System.out.println(list);
        //删除元素
        list.remove(1);
        System.out.println(list);
        //for循环遍历（索引遍历）
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(s);
        }




        //增强for循环遍历
        for (String s : list) {
            System.out.println(s);
        }
        //迭代器遍历
        var it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
        }
        //lambda表达式遍历
        list.forEach(System.out::println);
    }
}
