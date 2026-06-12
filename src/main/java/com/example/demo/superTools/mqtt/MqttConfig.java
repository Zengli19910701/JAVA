package com.example.demo.superTools.mqtt;

import com.alibaba.fastjson.JSONObject;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessagingException;
import sun.misc.BASE64Encoder;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Map;

/**
 * MQTT消费者配置
 *
 * @author cote
 * @since 2022-03-18
 */
@Slf4j
@Configuration
public class MqttConfig {
    // 入站通道名（消费者）
    public static final String CHANNEL_NAME_IN = "mqttInboundChannel";
    // 出站通道名（生产者）
    public static final String CHANNEL_NAME_OUT = "mqttOutboundChannel";
    public static final String FACTORY_NAME = "mqttPahoClientFactory";
    public static final String OPTIONS_NAME = "mqttConnectOptions";

    @PostConstruct
    public void init(){
        log.info("MyConfiguration initialized 11111");
        System.out.println("MqttConfig init  111");
    }

    @Resource
    private MqttProperties mqttProperties;

    public static String[] img = new String[]{"", "", ""};
    public static String msg="";
    public static String[] imgTime = new String[]{"","",""};
    public static long dataTime = 0L;

    /**
     * MQTT连接器选项
     * @throws Exception
     */
    @Bean(name = OPTIONS_NAME)
    public MqttConnectOptions mqttConnectOptions() throws Exception {
        MqttConnectOptions options = new MqttConnectOptions();

        //CA认证标识
//        boolean sslenable = mqttProperties.isSslenable();
//        if(sslenable) {
//            options.setSocketFactory(getSSlSocketFactory(mqttProperties.getCaCrtFile()));
//        }


        // 设置连接的用户名
        options.setUserName(mqttProperties.getUsername());
        // 设置连接的密码
        options.setPassword(mqttProperties.getPassword().toCharArray());
        options.setServerURIs(mqttProperties.getUrl().split(","));
        // 设置会话心跳时间，默认60秒。服务器会每隔（1.5 * KeepAlive）秒的时间向客户端发送心跳判断客户端是否在线，但这个方法并没有重连的机制
        options.setKeepAliveInterval(mqttProperties.getKeepalive());
        // 设置是否清空session，false表示服务器会保留客户端的连接记录，true表示每次连接到服务器都以新的身份连接
        options.setCleanSession(true);
        // 允许同时发送的消息数量，默认10
        options.setMaxInflight(10);
        // 设置超时时间，默认30秒
        options.setConnectionTimeout(30);
        // 自动重连
        options.setAutomaticReconnect(true);
        return options;
    }

    /**
     * MQTT客户端支持CA认证
     * @param crtFilePath
     * @return SSLSocketFactory
     * @throws Exception
     */
    public SSLSocketFactory getSSlSocketFactory(String crtFilePath) {
        SSLContext sslContext;
        try {
            sslContext = SSLContext.getInstance("TLS");
            // load CA certificate
            CertificateFactory fact = CertificateFactory.getInstance("X.509");
            InputStream inputStream = null;
            if(crtFilePath.startsWith("/")) {
                log.debug(crtFilePath);
                inputStream = FileUtils.openInputStream(new File(crtFilePath));
            }else {
                log.debug(crtFilePath);
                ClassPathResource classPathResource = new ClassPathResource(crtFilePath);
                inputStream = classPathResource.getInputStream();
            }
            X509Certificate caCert = (X509Certificate) fact.generateCertificate(inputStream);
            inputStream.close();
            // CA certificate is used to authenticate server
            KeyStore caKs = KeyStore.getInstance(KeyStore.getDefaultType());
            caKs.load(null, null);
            caKs.setCertificateEntry("ca-certificate", caCert);
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            tmf.init(caKs);

            sslContext.init(null, tmf.getTrustManagers(), null);
            return sslContext.getSocketFactory();
        } catch (Exception e) {
            log.error("mqtt客户端通过ssl连接broke失败--{}",e.getMessage());
            return null;
        }
    }

    /**
     * MQTT客户端
     *
     */
    @Bean(name = FACTORY_NAME)
    public MqttPahoClientFactory mqttPahoClientFactory(@Qualifier(OPTIONS_NAME) MqttConnectOptions options) {
        DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
        factory.setConnectionOptions(options);
        return factory;
    }

    /**
     * MQTT消费端订阅通道（消息入站）
     *
     */
    @Bean(name = CHANNEL_NAME_IN)
    public MessageChannel inboundChannel() {
        return new DirectChannel();
    }

    /**
     * MQTT消费端连接配置（消息入站）
     *
     */
    @Bean
    public MessageProducer inbound(@Qualifier(CHANNEL_NAME_IN) MessageChannel channel,
                                   @Qualifier(FACTORY_NAME) MqttPahoClientFactory factory) {
        // 可以同时消费（订阅）多个Topic
        MqttPahoMessageDrivenChannelAdapter adapter = new MqttPahoMessageDrivenChannelAdapter(
                mqttProperties.getCustomer().getClientIdPrefix(), factory,
                mqttProperties.getCustomer().getTopics().split(","));
        // 设置操作完成的超时时长，默认30000毫秒
        adapter.setCompletionTimeout(mqttProperties.getCustomer().getCompletionTimeout());
        // 配置默认消息转换器(qos=0, retain=false, charset=UTF-8)
        DefaultPahoMessageConverter converter = new DefaultPahoMessageConverter();
        converter.setPayloadAsBytes(true);
        adapter.setConverter(converter);
        // 0 至多一次，数据可能丢失
        // 1 至少一次，数据可能重复
        // 2 只有一次，且仅有一次，最耗性能
        adapter.setQos(mqttProperties.getCustomer().getQos());
        // 设置订阅通道
        adapter.setOutputChannel(channel);
        return adapter;
    }

    /**
     * MQTT消费端消息处理器（消息入站）
     *
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_IN)
    public MessageHandler inboundHandler() {
        return new MessageHandler() {
            @SneakyThrows
            @Override
            public void handleMessage(Message<?> message) throws MessagingException {
                Map<String, Object> headers = message.getHeaders();
                String topic = headers.get("mqtt_receivedTopic").toString();
                Object payload = message.getPayload();
                log.debug("----MQTT消费---- topic={}", topic != null ? topic.toString() : "");

                //String msg = new String((byte[]) message.getPayload(),"GB2312");
                if(topic.contains("msg/stb1") || topic.contains("msg/stb2") || topic.contains("msg/stb3")){
                    log.debug("==> received video: " + topic);
                    byte[] byteArray = (byte[]) payload;
                    DeCodeVideoImage(topic, byteArray);
                }else if(topic.contains("msg/stb"))
                {
                    String messageStb = new String((byte[]) payload);
                    log.debug("--------------> received new stb msg: " +  messageStb);
                    DeCodeStb(messageStb);
                }
                if(topic.contains("anchor/data"))
                {
                    dataTime = System.currentTimeMillis()/1000;
                    msg=new String((byte[]) payload);
                    log.debug("--------------> received new data: " +  msg);
                }

            }
        };
    }
    /**
     * MQTT生产端发布通道（消息出站）
     *
     */
    @Bean(name = CHANNEL_NAME_OUT)
    public MessageChannel outboundChannel() {
        return new DirectChannel();
    }

    /**
     * MQTT生产端发布处理器（消息出站）
     *
     */
    @Bean
    @ServiceActivator(inputChannel = CHANNEL_NAME_OUT)
    public MessageHandler outboundHandler(@Qualifier(FACTORY_NAME) MqttPahoClientFactory factory) {
        MqttPahoMessageHandler messageHandler = new MqttPahoMessageHandler(
                mqttProperties.getProducer().getClientIdPrefix() , factory);
        messageHandler.setAsync(true);
        messageHandler.setDefaultRetained(false);
        messageHandler.setDefaultTopic(mqttProperties.getProducer().getTopic());
        return messageHandler;
    }

    //获取解析的MQTT消息
    public String getMQTTMsg()
    {
        long now = System.currentTimeMillis()/1000;
        if(now - dataTime > 60){
            log.debug("mqtt data expired, remove now.");
            msg = "";
        }
        return msg;
    }

    //解析图片
    public JSONObject getImg(int num)
    {
        JSONObject object = new JSONObject();
        object.put("type", num);
        object.put("ts", imgTime[num-5]);
        object.put("payload", img[num-5]==null ? "" : img[num-5]);
        return object;
    }

    //字符转Bytes[]
    private byte[] getBytes (char[] chars) {
        Charset cs = Charset.forName ("UTF-8");
        CharBuffer cb = CharBuffer.allocate (chars.length);
        cb.put (chars);
        cb.flip ();
        ByteBuffer bb = cs.encode (cb);

        return bb.array();

    }

    //消息解码
    private void DeCodeStb(String message)
    {
        JSONObject jsonObject = JSONObject.parseObject(message.toString());
        String type=jsonObject.getString("type");
        String payload=jsonObject.getString("payload");
        JSONObject pyObject=JSONObject.parseObject(payload);
    }

    //消息转发到WebSocket
    private void pushToWebSocket(String pmsg) {
        try {
            log.debug("begin to send ws msg: " + pmsg);
            //WebSocket.sendMessageAll(pmsg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //视频图片按照Base64重编码
    private void DeCodeVideoImage(String topic, byte[] bytes)
    {
        if(bytes.length > 0)
        {
//			log.debug(message);
            String head="Content-Type:image/png\\r\\n\\r\\n";
            StringBuffer img64=new StringBuffer();

            img64.append("data:image/png;base64,");
            BASE64Encoder encoder = new BASE64Encoder();
            img64.append(encoder.encode(bytes));
            long now = System.currentTimeMillis();
            int num = Integer.valueOf(topic.substring(topic.length()-1)) - 1;

            if(img[num].equals(img64.toString())){
                log.warn("==========================> received replicated img: " + topic);
            }
            img[num]=(img64.toString());
            imgTime[num] = String.valueOf(now);
        }
    }

}
