package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = ReceiveStatusEnum.ReceiveStatusEnumDeserializer.class)
public enum ReceiveStatusEnum implements BaseEnum<ReceiveStatusEnum, String>{

    FIELD_0("0", "待下发"),

    FIELD_1("1", "下发中"),

    FIELD_2("2", "已下发"),

    FIELD_3("3", "已过期"),

    FIELD_4("4", "未完成"),

    FIELD_5("5", "下发失败"); 

    public final String code;

    public final String desc;

ReceiveStatusEnum(String code, String desc) {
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


    public static class ReceiveStatusEnumDeserializer extends JsonDeserializer<ReceiveStatusEnum>{

            @Override
            public ReceiveStatusEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (ReceiveStatusEnum anEnum : ReceiveStatusEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
