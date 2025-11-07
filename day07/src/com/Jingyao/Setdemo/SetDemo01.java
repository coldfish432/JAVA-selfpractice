package com.Jingyao.Setdemo;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo01 {

    public static void main(String[] args) {
        //set集合无序，不可重复，无索引
        //set集合的底层数据结构是哈希表（数组+链表+红黑树）
        //set集合的实现类有HashSet、LinkedHashSet、TreeSet
        //HashSet：无序，不可重复
        //LinkedHashSet：有序（按照添加顺序），不可重复
        //TreeSet：有序（按照元素的自然顺序或比较器顺序），不可重复

        //创建HashSet集合
        //Set<String> set = new HashSet<>(); //多态，经典代码,无序，不重复，无索引
        Set<String> set = new LinkedHashSet<>(); //有序，不重复，无索引
        set.add("java");
        set.add("python");
        set.add("c++");
        set.add("java");//重复元素添加失败
        System.out.println(set);
        //无索引，不能通过索引获取元素

        //创建TreeSet集合
        Set<Integer> treeSet = new TreeSet<>();//有序，不重复，无索引
        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(8);
        treeSet.add(1);
        System.out.println(treeSet);//按照元素的自然顺序排序
    }

}
