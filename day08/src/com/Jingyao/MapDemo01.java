package com.Jingyao;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class MapDemo01 {
    public static void main(String[] args) {
        //Map集合，存储一一对应的数据，由键决定特点
        //HashMap:无序，不重复，无索引，key可以为null，value可以为null
        Map<String,Integer> map = new HashMap<>();//多态，经典代码
        map.put("张三",18);
        map.put("李四",19);
        map.put("王五",20);
        map.put("张三",34);//key重复，value覆盖
        map.put(null,null);
        System.out.println(map);//{null=null, 张三=34, 李四=19, 王五=20}
        //LinkedHashMap:有序，不重复，无索引，key可以为null，value可以为null
        Map<String,Integer> map02 = new LinkedHashMap<>();
        map02.put("张三",18);
        map02.put("李四",19);
        map02.put("王五",20);
        map02.put("张三",34);//key重复，value覆盖
        map02.put(null,null);
        System.out.println(map02);//{张三=34, 李四=19, 王五=20, null=null
    }
}