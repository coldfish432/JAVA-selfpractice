package com.Jingyao.CollectionDemo;

import java.util.*;

public class CollectionDemo01 {
    static void main(String[] args) {
        //collection集合概述
        //1.list家族的集合：有序，可重复，可索引
        List<String> list = new ArrayList<>();
        list.add("java");
        list.add("python");
        list.add("c++");
        System.out.println(list);
        String s = list.get(1);
        System.out.println(s);

        //2.set家族的集合：无序，不可重复，无索引
        Set<String> set = new HashSet<>();
        set.add("java");
        set.add("python");
        set.add("c++");
        System.out.println(set);
    }
}
