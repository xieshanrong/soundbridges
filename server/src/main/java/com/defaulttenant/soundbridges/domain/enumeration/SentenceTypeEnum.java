package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = SentenceTypeEnum.SentenceTypeEnumDeserializer.class)
public enum SentenceTypeEnum implements BaseEnum<SentenceTypeEnum, String>{

    FIELD_0("0", "礼貌用语"),

    FIELD_1("1", "购物消费"),

    FIELD_2("2", "餐饮服务"),

    FIELD_3("3", "社区服务"),

    FIELD_4("4", "职场常用"),

    FIELD_5("5", "家庭/社交对话"); 

    public final String code;

    public final String desc;

SentenceTypeEnum(String code, String desc) {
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


    public static class SentenceTypeEnumDeserializer extends JsonDeserializer<SentenceTypeEnum>{

            @Override
            public SentenceTypeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (SentenceTypeEnum anEnum : SentenceTypeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
