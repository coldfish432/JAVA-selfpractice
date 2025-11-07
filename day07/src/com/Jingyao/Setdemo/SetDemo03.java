package com.Jingyao.Setdemo;

public class SetDemo03 {
    public static void main(String[] args) {
        //LinkedHashSet原理
        /*
        LinkedHashSet底层是一个哈希表和一个双向链表的结合体
        哈希表保证了元素的唯一性和快速访问
        双向链表维护了元素的插入顺序
        当我们向LinkedHashSet中添加元素时
        首先会检查哈希表中是否已经存在该元素
        如果不存在，则将元素添加到哈希表中
        同时将该元素添加到双向链表的末尾
        这样就保证了元素的唯一性和插入顺序
        当我们遍历LinkedHashSet时
        实际上是遍历双向链表，因此能够按照插入顺序访问元素
        这种设计使得LinkedHashSet在保持唯一性的同时
        还能够高效地维护元素的顺序
         */
    }
}
