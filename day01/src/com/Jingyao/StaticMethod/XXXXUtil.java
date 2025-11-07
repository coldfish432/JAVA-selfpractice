package com.Jingyao.StaticMethod;
//工具类，静态方法的应用，给予开发者一系列静态方法，直接用类名调用即可，提高复用性，并节省内存
public class XXXXUtil {

    private XXXXUtil() {}//工具类没有创建对象要求，建议私有工具类构造器

}
//静态方法可以直接访问静态成员，不能直接访问实例成员
//实例对象可以直接访问静态成员，也可以之际额访问实例成员
//实例方法可以出现this关键字，静态方法不能出现this关键字

