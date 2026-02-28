package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = PointpyeEnum.PointpyeEnumDeserializer.class)
public enum PointpyeEnum implements BaseEnum<PointpyeEnum, String>{

    FIELD_1("1", "小程序报名入口-报名入口点击次数"),

    FIELD_2("2", "任务一·语音评估-评估入口点击"),

    FIELD_3("3", "任务一·语音评估-完整流程时长"),

    FIELD_4("4", "任务一·语音评估-报告查看次数"),

    FIELD_5("5", "任务二·语音训练-单个语料包跟读启动"),

    FIELD_6("6", "任务二·语音训练-跟读完成时长"),

    FIELD_7("7", "任务二·语音训练-跟读中断次数"),

    FIELD_8("8", "任务二·语音训练-查看模型点击"),

    FIELD_9("9", "任务三·祝福语生成-祝福语功能进入次数"),

    FIELD_10("10", "任务三·祝福语生成-生成祝福预览次数"),

    FIELD_11("11", "任务三·祝福语生成-分享入口点击（分享渠道）"),

    FIELD_12("12", "任务三·祝福语生成-分享后回流次数"),

    FIELD_13("13", "奖励相关-奖励领取情况"),

    FIELD_14("14", "奖励相关-奖励入口点击次数"),

    FIELD_15("15", "留存与复访-复访时间间隔"),

    FIELD_16("16", "留存与复访-核心功能复访使用"); 

    public final String code;

    public final String desc;

PointpyeEnum(String code, String desc) {
        this.code = code; 
        this.desc = desc; 
    } 

    @JsonValue
    public String getJsonValue() {
        return this.code;
    } 

    @Override
    public String getCode() {
        return code;
    } 

    @Override
    public String getDesc() {
        return desc;
    } 


    public static class PointpyeEnumDeserializer extends JsonDeserializer<PointpyeEnum>{

            @Override
            public PointpyeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (PointpyeEnum anEnum : PointpyeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
