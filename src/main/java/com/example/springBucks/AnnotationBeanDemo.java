package com.example.springBucks;

import com.example.springBucks.autowire.AutowireBeanService;
import com.example.springBucks.component.DemoComponent;
import com.example.springBucks.config.AutowireConfig;
import com.example.springBucks.config.ComponentScanConfig;
import com.example.springBucks.component.DemoController;
import com.example.springBucks.component.DemoRepository;
import com.example.springBucks.component.DemoService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationBeanDemo {
    public static void main(String[] args) {
        // 获取context
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ComponentScanConfig.class);

        // component注解获取bean
        DemoComponent demoComponent = context.getBean("demoComponent", DemoComponent.class);
        System.out.println("component注解获取bean：" + demoComponent);

        // service注解获取bean
        DemoService demoService = context.getBean(DemoService.class);
        System.out.println("service注解获取bean：" + demoService);

        // repository注解获取bean
        DemoRepository demoRepository = context.getBean(DemoRepository.class);
        System.out.println("repository注解获取bean：" + demoRepository);

        // controller注解获取bean
        DemoController demoController = context.getBean(DemoController.class);
        System.out.println("controller注解获取bean：" + demoController);

        // 获取context
        AnnotationConfigApplicationContext autowireContext = new AnnotationConfigApplicationContext(AutowireConfig.class);

        // autowire注解获取bean
        AutowireBeanService autowireBeanService = autowireContext.getBean(AutowireBeanService.class);
        System.out.println("autowire注解获取bean：" + autowireBeanService);
    }
}
