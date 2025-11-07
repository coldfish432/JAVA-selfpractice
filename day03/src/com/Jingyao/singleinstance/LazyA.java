package com.Jingyao.singleinstance;
//懒汉式单例
public class LazyA {
    private static LazyA instance;
    private LazyA() {

    }

    public static LazyA getInstance() {
        if(instance == null) {
            instance = new LazyA();
        }
        return instance;
    }
}
