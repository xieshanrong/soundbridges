package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = IdentityVerificationStatusEnumEnum.IdentityVerificationStatusEnumEnumDeserializer.class)
public enum IdentityVerificationStatusEnumEnum implements BaseEnum<IdentityVerificationStatusEnumEnum, Long>{

    FIELD_1(1L, "已核验"),

    FIELD_2(2L, "未核验"); 

    public final Long code;

    public final String desc;

IdentityVerificationStatusEnumEnum(Long code, String desc) {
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


    public static class IdentityVerificationStatusEnumEnumDeserializer extends JsonDeserializer<IdentityVerificationStatusEnumEnum>{

            @Override
            public IdentityVerificationStatusEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (IdentityVerificationStatusEnumEnum anEnum : IdentityVerificationStatusEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
