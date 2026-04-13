package com.agent.modules.function.core;

import com.agent.modules.function.annotation.Function;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct; // 这里已修复
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FunctionRegistry {

    private final Map<String, Method> functionMethods = new ConcurrentHashMap<>();
    private final Map<String, Object> functionBeans = new ConcurrentHashMap<>();
    private final ApplicationContext applicationContext;

    public FunctionRegistry(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @PostConstruct
    public void init() {
        Map<String, Object> serviceBeans = applicationContext.getBeansWithAnnotation(org.springframework.stereotype.Service.class);

        for (Object bean : serviceBeans.values()) {
            Method[] methods = bean.getClass().getDeclaredMethods();
            for (Method method : methods) {
                Function function = method.getAnnotation(Function.class);
                if (function != null) {
                    functionMethods.put(function.name(), method);
                    functionBeans.put(function.name(), bean);
                }
            }
        }
    }

    public Method getMethod(String functionName) {
        return functionMethods.get(functionName);
    }

    public Object getBean(String functionName) {
        return functionBeans.get(functionName);
    }
}
