package org.springframework.beans.factory.config;

public interface SingleBeanRegistry {

    Object getSingleton(String beanName);
}
