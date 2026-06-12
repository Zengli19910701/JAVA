package com.example.demo;

import com.csicit.ace.common.annotation.AceInitScan;
import com.example.demo.superTools.mqtt.Callback;
import com.example.demo.superTools.mqtt.MqttServer;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication(exclude= {DataSourceAutoConfiguration.class})
@EnableTransactionManagement
@EnableScheduling
@AceInitScan("com.example.demo")
//@EnableFeignClients("com.csicit.ace")
@ComponentScan({"com.csicit.ace", "com.example.demo"})
@MapperScan({"com.example.demo.*.mapper"})
public class SzfADemoApplication {

    public static void main(String[] args) throws MqttException {
        SpringApplication.run(SzfADemoApplication.class, args);
        //SpringApplication.run(SzfADemoApplication.class, args);
        System.out.println("-------应用启动-------");



//        MqttServer ms = new MqttServer();
//        ms.setMqttClient("admin", "public", new Callback());
//        ms.sub("wmmp/#");//+ 通配一层，# 通配多层
    }

}
