package com.example.demo.superTools.mqtt;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "mqtt")
public class MqttProperties {
    private String url;
    private String username;
    private String password;
    private String clientId;
    /** 单位：秒*/
    private Integer keepalive;
    private String subscribeRoot;
    private boolean sslenable;

    private MqttCustomer customer;
    private MqttProducer producer;
}
