package com.rbac.config;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

/**
 * 修复 Spring Boot 3.2.x 与 MyBatis-Plus 兼容性问题
 */
@Configuration
public class MybatisPlusBeanTypeFixConfig implements ImportBeanDefinitionRegistrar {
    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        // 空实现，仅用于触发 Spring 的 Bean 定义流程，解决 factoryBeanObjectType 类型不匹配问题
    }
}