package org.springframework.beans.factory.support;

import cn.hutool.core.bean.BeanUtil;
import org.springframework.beans.BeansException;
import org.springframework.beans.PropertyValue;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanReference;

import java.lang.reflect.Method;

public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory{

    private InstantiationStrategy instantiationStrategy = new SimpleInstantiationStrategy();

    @Override
    protected Object createBean(String beanName, BeanDefinition beanDefinition) throws BeansException {
        return doCreateBean(beanName, beanDefinition);
    }

    protected Object doCreateBean(String beanName,BeanDefinition beanDefinition) {
        Class beanClass = beanDefinition.getBeanClass();
        Object bean = null;
        try {
            bean = createBeanInstance(beanDefinition);
            // 为 bean 填充属性值
            applyPropertyValues(beanName,bean,beanDefinition);
        } catch (Exception e) {
            throw new BeansException("Instantiation of bean failed",e);
        }

        addSingleton(beanName,bean);
        return bean;
    }

    // 为 bean 填充属性值
    protected Object createBeanInstance(BeanDefinition beanDefinition) {
        return getInstantiationStrategy().instantiate(beanDefinition);
    }

    protected void applyPropertyValues(String beanName,Object bean,BeanDefinition beanDefinition) {
        try {
            Class beanClass = beanDefinition.getBeanClass();

            for (PropertyValue propertyValue : beanDefinition.getPropertyValues().getPropertyValues()) {
                String name = propertyValue.getName(); // eg: userName
                Object value = propertyValue.getValue(); // eg: Tom
                if (value instanceof BeanReference) {
                    // beanA 依赖 beanB，先实例化 beanB
                    BeanReference beanReference = (BeanReference) value;
                    value = getBean(beanReference.getBeanName());
                }

                /*// 通过属性的 set 方法设置属性
                Class<?> type = beanClass.getDeclaredField(name).getType(); // 拿到类型 String,Integer...
                String methodName = "set" + name.substring(0,1).toUpperCase() + name.substring(1); // setUserName
                Method method = beanClass.getDeclaredMethod(methodName,new Class[]{type}); // 拿到方法
                method.invoke(bean,new Object[]{value}); // 执行方法*/

                // 通过反射设置属性
                BeanUtil.setFieldValue(bean,name,value);
            }

        } catch (Exception ex) {
            throw new BeansException("Error setting property values for bean: " + beanName,ex);
        }
    }

    public InstantiationStrategy getInstantiationStrategy() {
        return instantiationStrategy;
    }

    public void setInstantiationStrategy(InstantiationStrategy instantiationStrategy) {
        this.instantiationStrategy = instantiationStrategy;
    }
}
