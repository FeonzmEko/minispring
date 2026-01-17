package org.springframework.beans;

public class BeansException extends RuntimeException {

    // 1. 只传递错误信息
    public BeansException(String message) {
        super(message);
    }

    // 2. 传递错误信息，并包装原始的异常原因
    public BeansException(String msg,Throwable cause) {
        super(msg,cause);
    }
}
