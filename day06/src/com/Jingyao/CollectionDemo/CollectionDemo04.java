package com.Jingyao.CollectionDemo;

import java.util.ArrayList;

public class CollectionDemo04 {
    public static void main(String[] args) {
        //并发修改异常问题
        ArrayList<String> list = new ArrayList<>();
        list.add("java");
        list.add("python");
        list.add("c++");
        list.add("c");
        list.add("c#");
        //删除含有c的元素
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (s.contains("c")) {
                list.remove(s);
                i--;//删除元素后，索引前移一位,防止跳过下一个元素
            }
        }
        System.out.println(list);
        System.out.println("--------");
        //倒着遍历删除含有c的元素，避免并发修改异常
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("java");
        list2.add("python");
        list2.add("c++");
        list2.add("c");
        list2.add("c#");
        for (int i = list2.size() - 1; i >= 0; i--) {
            String s = list2.get(i);
            if (s.contains("c")) {
                list2.remove(s);
            }
        }
        System.out.println(list2);
        System.out.println("--------");
        //使用迭代器删除含有c的元素，避免并发修改异常
        ArrayList<String> list3 = new ArrayList<>();
        list3.add("java");
        list3.add("python");
        list3.add("c++");
        list3.add("c");
        list3.add("c#");
        var it = list3.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.contains("c")) {
                it.remove();
            }
        }
        System.out.println(list3);
        //曾强for循环不能删除元素，会报并发修改异常
        // for (String s : list3) {
        //     if (s.contains("c")) {
        //         list3.remove(s);
        //     }
        // }
        // System.out.println(list3);
        //lambda表达式不能删除元素，会报并发修改异常
        // list3.forEach(s -> {
        //     if (s.contains("c")) {
        //         list3.remove(s);
        //     }
        // });
        // System.out.println(list3);
    }
}
