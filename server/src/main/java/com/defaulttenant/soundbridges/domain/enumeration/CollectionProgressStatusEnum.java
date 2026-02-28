package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = CollectionProgressStatusEnum.CollectionProgressStatusEnumDeserializer.class)
public enum CollectionProgressStatusEnum implements BaseEnum<CollectionProgressStatusEnum, String>{

    FIELD_0("0", "进行中"),

    FIELD_1("1", "待开始"),

    FIELD_2("2", "已完成"),

    FIELD_3("3", "模型训练中"); 

    public final String code;

    public final String desc;

CollectionProgressStatusEnum(String code, String desc) {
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


    public static class CollectionProgressStatusEnumDeserializer extends JsonDeserializer<CollectionProgressStatusEnum>{

            @Override
            public CollectionProgressStatusEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (CollectionProgressStatusEnum anEnum : CollectionProgressStatusEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
