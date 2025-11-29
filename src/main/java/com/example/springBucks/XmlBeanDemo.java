package com.example.springBucks;

import com.example.springBucks.entity.po.DemoBean;
import com.example.springBucks.entity.po.DemoBeanAuto;
import com.example.springBucks.entity.po.DemoOneBean;
import com.example.springBucks.entity.po.DemoTwoBean;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 加载xml获取bean
 */
public class XmlBeanDemo {
    public static void main(String[] args) {
        // 加载xml
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 通过id获取bean
        DemoOneBean demoOneBean = context.getBean("demoOneBean", DemoOneBean.class);
        System.out.println("xml通过id获取bean：" + demoOneBean);

        // 通过别名获取bean
        DemoTwoBean demoTwoBean = context.getBean("two", DemoTwoBean.class);
        System.out.println("xml通过别名获取bean：" + demoTwoBean);

        // 通过构造器获取bean
        DemoBean demoBean = context.getBean("demoBean", DemoBean.class);
        System.out.println("xml通过构造器获取bean：" + demoBean);

        // 通过setter获取bean
        DemoBean demoBeanOne = context.getBean("demoBeanOne", DemoBean.class);
        System.out.println("xml通过setter获取bean：" + demoBeanOne);

        // 自动装配
        DemoBeanAuto demoBeanAutoByName = context.getBean("demoBeanAutoByName", DemoBeanAuto.class);
        System.out.println("xml通过自动装配byName获取bean：" + demoBeanAutoByName);
        DemoBeanAuto demoBeanAutoByType = context.getBean("demoBeanAutoByType", DemoBeanAuto.class);
        System.out.println("xml通过自动装配byType获取bean：" + demoBeanAutoByType);
    }
}
