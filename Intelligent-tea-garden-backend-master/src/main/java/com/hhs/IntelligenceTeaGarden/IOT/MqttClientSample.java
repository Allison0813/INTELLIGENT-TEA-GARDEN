package com.hhs.IntelligenceTeaGarden.IOT;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttClientSample {

    public static void main(String[] args) throws Exception {
        String broker = "ssl://a1QM5GiwmYO.iot-as-mqtt.cn-shanghai.aliyuncs.com:443";
        // 新设备的mqtt连接参数
        String clientId = "a1QM5GiwmYO.Java-backend|securemode=2,signmethod=hmacsha256,timestamp=1732260880540|";
        // 客户端ID
        String username = "Java-backend&a1QM5GiwmYO";
        // 用户名
        String password = "741bf9eeea6a4210305f879c2290742b518392f07a904a7afb221c95adaabb5d";
        // 密码
        MqttClient client = new MqttClient(broker, clientId);
        MqttConnectOptions options = new MqttConnectOptions();
        options.setUserName(username);
        options.setPassword(password.toCharArray());
        options.setCleanSession(true);
        options.setAutomaticReconnect(true);

        client.setCallback(new MqttCallback() {
            @Override
            public void connectionLost(Throwable cause) {
                System.out.println("Connection lost: " + cause.getMessage());
            }

            @Override
            public void messageArrived(String topic, MqttMessage message) throws Exception {
                String s = new String(message.getPayload());
                JsonElement element = JsonParser.parseString(s);
                JsonObject obj = element.getAsJsonObject();
                String deviceName = obj.getAsJsonPrimitive("deviceName").getAsString();
                JsonObject items = obj.getAsJsonObject("items");
                int SoilTemperature = items.getAsJsonObject("tem").getAsJsonPrimitive("value").getAsInt();
                //float SoilMoisture = items.getAsJsonObject("SoilMoisture").getAsJsonPrimitive("value").getAsFloat();
                //int SoilMoisture = items.getAsJsonObject("SoilMoisture").getAsJsonPrimitive("value").getAsInt();
                //System.out.println(s);
                System.out.println("真实设备名称:"+deviceName);
                System.out.println("土壤温度:"+SoilTemperature+" ");
                //System.out.println("土壤湿度:"+SoilMoisture);
                //System.out.println("收到真实设备发给云端平台的具体数据信息:"+items);
            }

            @Override
            public void deliveryComplete(IMqttDeliveryToken token) {
                System.out.println("Delivery complete");
            }
        });

        client.connect(options);
        // 替换为传感器设备上传数据的Topic
        client.subscribe("/sys/a1QM5GiwmYO/Java-backend/thing/event/property/post");
        System.out.println("Connected and subscribed---------已成功连接阿里云物联网平台");
    }
}


