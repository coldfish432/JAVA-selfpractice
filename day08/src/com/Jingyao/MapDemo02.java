package com.Jingyao;

import java.util.*;

public class MapDemo02 {
    public static void main(String[] args) {
        //Map集合常用方法
        Map<String,Integer> map = new LinkedHashMap<>();
        map.put("张三",18);
        map.put("李四",19);
        map.put("王五",20);
        System.out.println(map);//{张三=18, 李四=19, 王五=20}
        System.out.println(map.get("李四"));//19
        System.out.println(map.containsKey("王五"));//true
        System.out.println(map.containsValue(20));//true
        System.out.println(map.remove("张三"));//18
        System.out.println(map);//{李四=19, 王五=20}
        System.out.println(map.size());//2

        //获取所有key的集合
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + "---->" + map.get(key));
        }
        //获取所有value的集合
        Collection<Integer> values = map.values();
        for (Integer value : values) {
            System.out.println(value);
        }

        map.clear();
        System.out.println(map);//{}

    }
}
