package org.springframework.beans.factory.support;

// BeanDefinition注册表接口

import org.springframework.beans.factory.config.BeanDefinition;

public interface BeanDefinitionRegistry {

    // 向注册表中注册 BeanDefinition
    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
}
