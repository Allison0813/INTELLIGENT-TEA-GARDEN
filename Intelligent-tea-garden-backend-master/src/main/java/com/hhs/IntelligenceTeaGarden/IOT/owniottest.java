//package com.hhs.IntelligenceTeaGarden.IOT;
//
//import com.google.gson.JsonElement;
//import com.google.gson.JsonObject;
//import com.google.gson.JsonParser;
//import org.springframework.beans.factory.annotation.Value;
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.*;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.PostConstruct;
//import javax.annotation.Resource;
//@Component
//@Slf4j
//public class owniottest {
//
//    @Resource
//    private SensorDataService sensorDataService;
//
//    //以下设置为物联网平台端（即云端设备）的MQTT连接参数
//    @Value("${iot.broker}")
//    private String broker;
//
//    @Value("${iot.clientId}")
//    private String clientId;
//
//    @Value("${iot.username}")
//    private String username;
//
//    @Value("${iot.password}")
//    private String password;
//
//    @Value("${iot.topicFilter}")
//    private String Topic;
//
//    @PostConstruct
//    public void init() {
//    try{
//        MqttClient client = new MqttClient(broker,clientId);
//        MqttConnectOptions options = new MqttConnectOptions();
//        options.setUserName(username);
//        options.setPassword(password.toCharArray());
//        options.setCleanSession(true);
//        options.setAutomaticReconnect(true);
//
//        client.setCallback(new MqttCallback() {
//            @Override
//            public void connectionLost(Throwable cause) {
//                System.out.println("Connection lost: " + cause.getMessage());
//            }
//
//            @Override
//            public void messageArrived(String topic, MqttMessage message) throws Exception {
//                String s = new String(message.getPayload());
//                JsonElement element = JsonParser.parseString(s);
//                JsonObject obj = element.getAsJsonObject();
//                String deviceName = obj.getAsJsonPrimitive("deviceName").getAsString();
//                JsonObject items = obj.getAsJsonObject("items");
//                float SoilTemperature = items.getAsJsonObject("SoilTemperature").getAsJsonPrimitive("value").getAsFloat();
//                float SoilMoisture = items.getAsJsonObject("SoilMoisture").getAsJsonPrimitive("value").getAsFloat();
//
//                log.info("真实模拟设备名称:"+deviceName);
//                log.info("土壤温度:"+SoilTemperature+"土壤湿度:"+SoilMoisture);
//                log.info(s);
//                sensorDataService.setSoilTemperature(SoilTemperature);
//                sensorDataService.setSoilMoisture(SoilMoisture);
//            }
//
//            @Override
//            public void deliveryComplete(IMqttDeliveryToken token) {
//                System.out.println("Delivery complete");
//            }
//        });
//
//        client.connect(options);
//        client.subscribe(Topic);
//        log.info("Connected and subscribed-------已成功连接阿里云物联网平台");
//    }
//    catch (MqttException e) {
//        throw new RuntimeException(e);
//    }
//  }
//}
