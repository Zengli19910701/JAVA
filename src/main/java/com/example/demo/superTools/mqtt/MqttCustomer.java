package com.example.demo.superTools.mqtt;

import lombok.Data;

@Data
public class MqttCustomer {
    private String clientIdPrefix;
    private String topics;
    private int qos;
    private long completionTimeout;
}
