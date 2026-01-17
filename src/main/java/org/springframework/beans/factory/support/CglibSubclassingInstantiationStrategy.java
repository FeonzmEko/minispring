package org.springframework.beans.factory.support;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;

public class CglibSubclassingInstantiationStrategy implements InstantiationStrategy{

    // 使用 cglib 动态生成子类

    @Override
    public Object instantiate(BeanDefinition beanDefinition) throws BeansException {
        // TODO  实现 cglib 动态生成子类
        throw new UnsupportedOperationException("CGLIB instantiation strategy is not supported");
    }
}
