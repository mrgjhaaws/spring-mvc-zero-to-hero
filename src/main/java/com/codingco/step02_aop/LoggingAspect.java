package com.codingco.step02_aop;

public class LoggingAspect {
    public void logBefore() {
        System.out.println("Before calling getAllBooks");
    }

    public void logAfter() {
        System.out.println("After calling getAllBooks");
    }
}
