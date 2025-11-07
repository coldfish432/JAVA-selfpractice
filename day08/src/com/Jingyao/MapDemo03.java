package com.Jingyao;

import java.util.HashMap;
import java.util.Map;

public class MapDemo03 {
    public static void main(String[] args) {
        //Map集合遍历
        Map<String,Integer> map = new HashMap<>();
        map.put("张三",18);
        map.put("李四",19);
        map.put("王五",20);
        //1.通过keySet获取所有的key，通过key获取value
        for (String key : map.keySet()) {
            Integer value = map.get(key);
            System.out.println(key + "---->" + value);
        }
        System.out.println("=========");
        //2.通过entrySet获取键值对对象的集合
        for (Map.Entry<String, Integer> entry : map.entrySet()) { //for(数据类型 变量名 : 集合或数组)
            String key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println(key + "---->" + value);
        }
        //3.通过Lambda表达式遍历
        System.out.println("=========");
        map.forEach((k,v) -> System.out.println(k + "---->" + v));
    }
}
