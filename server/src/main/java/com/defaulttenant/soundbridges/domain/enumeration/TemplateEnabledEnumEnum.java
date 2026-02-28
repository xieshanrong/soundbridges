package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = TemplateEnabledEnumEnum.TemplateEnabledEnumEnumDeserializer.class)
public enum TemplateEnabledEnumEnum implements BaseEnum<TemplateEnabledEnumEnum, String>{

    FIELD_0("0", "停用"),

    FIELD_1("1", "启用"); 

    public final String code;

    public final String desc;

TemplateEnabledEnumEnum(String code, String desc) {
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


    public static class TemplateEnabledEnumEnumDeserializer extends JsonDeserializer<TemplateEnabledEnumEnum>{

            @Override
            public TemplateEnabledEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (TemplateEnabledEnumEnum anEnum : TemplateEnabledEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
