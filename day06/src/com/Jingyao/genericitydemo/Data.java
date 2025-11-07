package com.Jingyao.genericitydemo;
//泛型接口
public interface Data<T> {
    void add(T t);
    void remove(T t);
    void update(T t);
    T get(int i);
}
