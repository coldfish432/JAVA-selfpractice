package com.Jingyao.CollectionDemo;

import java.util.*;

public class CollectionDemo02 {
    public static void main(String[] args) {

        //collection提供的常用功能
        Collection<String> coll = new ArrayList<>();
        //1.添加元素
        coll.add("java");
        coll.add("python");
        coll.add("c++");
        System.out.println(coll);
        //2.删除元素
        coll.remove("c++");
        System.out.println(coll);
        //3.判断是否包含某个元素
        boolean b = coll.contains("java");
        System.out.println(b);
        //4.判断集合是否为空
        boolean b1 = coll.isEmpty();
        System.out.println(b1);
        //5.获取集合元素个数
        int size = coll.size();
        System.out.println(size);
        //6.清空集合
        coll.clear();
        System.out.println(coll);
        //7.集合转换为数组
        coll.add("java");
        coll.add("python");
        coll.add("c++");
        //方法1
        Object[] arr = coll.toArray();
        System.out.println(Arrays.toString(arr));
        //方法2
        String[] arr2 = coll.toArray(String[]::new);
        System.out.println(Arrays.toString(arr2));
    }
}
