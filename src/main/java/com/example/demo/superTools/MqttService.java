package com.example.demo.superTools;

import com.example.demo.interFaces.ZDHttpToMQTT;
import com.example.demo.superTools.mqtt.MqttGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

/**
 * @author acker
 * @comments MqttService
 * @date 2022/11/23 12:09
 */

@Service
public class MqttService {

    private static final Logger log = LoggerFactory.getLogger(ZDHttpToMQTT.class);

    @Resource
    MqttGateway mqttGateway;

    public int Pub(String topic,String msg)
    {
        mqttGateway.sendToMqtt(topic, 1, msg);
        log.debug("Message published to topic {}: " + topic + "\n encrypted string: " + msg, topic);
        //推送成功
        return 1;
    }
}
