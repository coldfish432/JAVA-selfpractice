package com.Jingyao.Interface;
//接口，
interface Interface {
    //默认方法
    default void A(){}
    //静态方法
    static void B(){}
    //私有方法，只能接口内调用
    private void C(){}
    //子类必须实现
    void D();
}
