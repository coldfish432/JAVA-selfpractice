package com.Jingyao.ListDemo;

public class ArrayListDemo {
    public static void main(String[] args) {
        //ArrayList底层原理
        //ArrayList底层是一个动态数组，初始容量为10
        //当添加元素时，如果超过了当前容量，会进行扩容，扩容为原来的1.5倍
        //扩容时，会创建一个新的数组，并将原数组的元素复制到新数组中
        //因此，频繁的添加元素会导致频繁的扩容，影响性能
        //如果知道要添加的元素个数，可以在创建ArrayList时指定初始容量，避免频繁扩容
        //优点：查询速度快，通过地址值和索引查询，查询任意元素时间复杂度相同，O(1)
        //缺点：增删速度慢，可能需要移动很多数据；浪费内存空间
    }
}
