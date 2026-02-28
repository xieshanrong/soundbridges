package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = IdentityVerificationStatusEnum.IdentityVerificationStatusEnumDeserializer.class)
public enum IdentityVerificationStatusEnum implements BaseEnum<IdentityVerificationStatusEnum, String>{

    FIELD_1("1", "审核通过"),

    FIELD_0("0", "审核中"),

    FIELD_2("2", "审核不通过"),

    FIELD_4("4", "已经报名"); 

    public final String code;

    public final String desc;

IdentityVerificationStatusEnum(String code, String desc) {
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


    public static class IdentityVerificationStatusEnumDeserializer extends JsonDeserializer<IdentityVerificationStatusEnum>{

            @Override
            public IdentityVerificationStatusEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (IdentityVerificationStatusEnum anEnum : IdentityVerificationStatusEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
