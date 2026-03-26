//package com.hhs.IntelligenceTeaGarden.IOT;
//
//import com.google.gson.JsonElement;
//import com.google.gson.JsonObject;
//import com.google.gson.JsonParser;
//import lombok.extern.slf4j.Slf4j;
//import org.eclipse.paho.client.mqttv3.*;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.PostConstruct;
//import javax.annotation.Resource;
//
//
//@Component
//@Slf4j
//public class IotConfig {
//    @Resource
//    private SensorDataService sensorDataService;
//
//    //以下设置为物联网平台端（即云端设备）的MQTT连接参数
//    @Value("${iotConfig.broker}")
//    private String broker;
//
//    @Value("${iotConfig.clientId}")
//    private String clientId;
//
//    @Value("${iotConfig.username}")
//    private String username;
//
//    @Value("${iotConfig.password}")
//    private String password;
//
//    @Value("${iotConfig.topicFilter}")
//    private String Topic;
//
//    @PostConstruct
//    public void init() {
//        try{
//            MqttClient client = new MqttClient(broker,clientId);
//            MqttConnectOptions options = new MqttConnectOptions();
//            options.setUserName(username);
//            options.setPassword(password.toCharArray());
//            options.setCleanSession(true);
//            options.setAutomaticReconnect(true);
//
//            client.setCallback(new MqttCallback() {
//                @Override
//                public void connectionLost(Throwable cause) {
//                    System.out.println("Connection lost: " + cause.getMessage());
//                }
//
//                @Override
//                public void messageArrived(String topic, MqttMessage message) throws Exception {
//                    String s = new String(message.getPayload());
//                    JsonElement element = JsonParser.parseString(s);
//                    JsonObject obj = element.getAsJsonObject();
//                    String deviceName = obj.getAsJsonPrimitive("deviceName").getAsString();
//                    JsonObject items = obj.getAsJsonObject("items");
//                    int SoilTemperature = items.getAsJsonObject("tem").getAsJsonPrimitive("value").getAsInt();
//                    //float SoilMoisture = items.getAsJsonObject("SoilMoisture").getAsJsonPrimitive("value").getAsFloat();
//                    //int SoilMoisture = items.getAsJsonObject("SoilMoisture").getAsJsonPrimitive("value").getAsInt();
//                    //log.info(s);
//                    log.info("真实设备名称:"+deviceName);
//                    log.info("土壤温度:"+SoilTemperature+" ");
//                    //log.info("土壤湿度:"+SoilMoisture);
//                    //log.info("收到真实设备发给云端平台的具体数据信息:"+items);
//                    sensorDataService.setSoilTemperature(SoilTemperature);
//                    sensorDataService.setSoilMoisture(SoilMoisture);
//                }
//
//                @Override
//                public void deliveryComplete(IMqttDeliveryToken token) {
//                    System.out.println("Delivery complete");
//                }
//            });
//
//            client.connect(options);
//            client.subscribe(Topic);
//            log.info("Connected and subscribed-------已成功连接阿里云物联网平台");
//        }
//        catch (MqttException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
