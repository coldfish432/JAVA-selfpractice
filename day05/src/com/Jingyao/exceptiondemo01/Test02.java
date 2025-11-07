package com.Jingyao.exceptiondemo01;
//用来查找bug，代替return，作为特殊返回值通知调用者代码执行情况
public class Test02 {
    static void main(String[] args) {

        try {
            System.out.println(divide(10, 0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int divide(int dividend, int divisor) throws Exception {

        if (divisor == 0) {
            //替代return
            //throw new RuntimeException("除数为0！！");//抛出异常
            throw new Exception("除数为0！！");//或者抛出编译时异常
        }
        int result = dividend / divisor;
        return result;

    }
}
