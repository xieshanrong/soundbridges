package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = QuestionTypeEnumEnum.QuestionTypeEnumEnumDeserializer.class)
public enum QuestionTypeEnumEnum implements BaseEnum<QuestionTypeEnumEnum, String>{

    FIELD_0("0", "功能异常"),

    FIELD_1("1", "产品建议"),

    FIELD_2("2", "页面问题"),

    FIELD_3("3", "其他问题"); 

    public final String code;

    public final String desc;

QuestionTypeEnumEnum(String code, String desc) {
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


    public static class QuestionTypeEnumEnumDeserializer extends JsonDeserializer<QuestionTypeEnumEnum>{

            @Override
            public QuestionTypeEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (QuestionTypeEnumEnum anEnum : QuestionTypeEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
