package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = FunctionStatusEnum.FunctionStatusEnumDeserializer.class)
public enum FunctionStatusEnum implements BaseEnum<FunctionStatusEnum, Long>{

    FIELD_1(1L, "启用"),

    FIELD_0(0L, "停用"); 

    public final Long code;

    public final String desc;

FunctionStatusEnum(Long code, String desc) {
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


    public static class FunctionStatusEnumDeserializer extends JsonDeserializer<FunctionStatusEnum>{

            @Override
            public FunctionStatusEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (FunctionStatusEnum anEnum : FunctionStatusEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
