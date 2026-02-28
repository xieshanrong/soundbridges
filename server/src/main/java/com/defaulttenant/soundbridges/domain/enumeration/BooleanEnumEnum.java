package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = BooleanEnumEnum.BooleanEnumEnumDeserializer.class)
public enum BooleanEnumEnum implements BaseEnum<BooleanEnumEnum, Long>{

    FIELD_0(0L, "否"),

    FIELD_1(1L, "是"); 

    public final Long code;

    public final String desc;

BooleanEnumEnum(Long code, String desc) {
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


    public static class BooleanEnumEnumDeserializer extends JsonDeserializer<BooleanEnumEnum>{

            @Override
            public BooleanEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (BooleanEnumEnum anEnum : BooleanEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
