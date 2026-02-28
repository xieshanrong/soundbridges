package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = SelfDirectedPracticeTypeEnum.SelfDirectedPracticeTypeEnumDeserializer.class)
public enum SelfDirectedPracticeTypeEnum implements BaseEnum<SelfDirectedPracticeTypeEnum, String>{

    FIELD_0("0", "音"),

    FIELD_1("1", "词"),

    FIELD_2("2", "句"),

    FIELD_3("3", "文"); 

    public final String code;

    public final String desc;

SelfDirectedPracticeTypeEnum(String code, String desc) {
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


    public static class SelfDirectedPracticeTypeEnumDeserializer extends JsonDeserializer<SelfDirectedPracticeTypeEnum>{

            @Override
            public SelfDirectedPracticeTypeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (SelfDirectedPracticeTypeEnum anEnum : SelfDirectedPracticeTypeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
