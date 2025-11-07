package com.Jingyao.exceptiondemo01;
//自定义编译时异常（不建议自定义编译异常）
public class JingyaoAgeIllegalExpection extends Exception{
    public JingyaoAgeIllegalExpection(){}
    public JingyaoAgeIllegalExpection(String message){
        super(message);
    }
}
