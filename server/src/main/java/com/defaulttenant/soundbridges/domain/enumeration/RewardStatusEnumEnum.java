package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = RewardStatusEnumEnum.RewardStatusEnumEnumDeserializer.class)
public enum RewardStatusEnumEnum implements BaseEnum<RewardStatusEnumEnum, Long>{

    FIELD_0(0L, "未领取"),

    FIELD_2(2L, "已领取"); 

    public final Long code;

    public final String desc;

RewardStatusEnumEnum(Long code, String desc) {
        this.code = code; 
        this.desc = desc; 
    } 

    @JsonValue
    public Long getJsonValue() {
        return this.code;
    } 

    @Override
    public Long getCode() {
        return code;
    } 

    @Override
    public String getDesc() {
        return desc;
    } 


    public static class RewardStatusEnumEnumDeserializer extends JsonDeserializer<RewardStatusEnumEnum>{

            @Override
            public RewardStatusEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (RewardStatusEnumEnum anEnum : RewardStatusEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
