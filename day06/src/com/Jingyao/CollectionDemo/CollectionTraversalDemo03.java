package com.Jingyao.CollectionDemo;
import java.util.*;

public class CollectionTraversalDemo03 {
    //Collection家族遍历方式
    public static void main(String[] args) {
        //方式一：迭代器遍历
        Collection<String> coll = new ArrayList<>();
        coll.add("java");
        coll.add("python");
        coll.add("c++");
        coll.add("c");
        //迭代器遍历
        //获取迭代器
        Iterator<String> it = coll.iterator();
        //使用迭代器遍历集合
        while (it.hasNext()) {//判断是否有下一个元素(问一次）
            String s = it.next();//获取下一个元素（取一次）
            System.out.println(s);
        }
        System.out.println("--------");
        //方式二：增强for循环遍历，简化版迭代器遍历
        for (String s : coll) {
            System.out.println(s);
        }
        //方式三：lambda表达式遍历
        System.out.println("--------");
        //coll.forEach(new Consumer<String>(){
        //    @Override
        //    public void accept(String s) {
        //        System.out.println(s);
        //    }
        //});
        //↓
        //coll.forEach(s -> System.out.println(s));
        //↓
        coll.forEach(System.out::println);
        //方式四：转换为数组遍历
        System.out.println("--------");
        Object[] arr = coll.toArray();
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
         }
    }
}
