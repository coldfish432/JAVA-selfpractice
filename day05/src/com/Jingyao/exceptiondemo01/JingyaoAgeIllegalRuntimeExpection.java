package com.Jingyao.exceptiondemo01;
//自定义运行时异常（建议自定义运行时异常）
public class JingyaoAgeIllegalRuntimeExpection extends RuntimeException{
    public JingyaoAgeIllegalRuntimeExpection(){}
    public JingyaoAgeIllegalRuntimeExpection(String msg){
        super(msg);
    }
}
