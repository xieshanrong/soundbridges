package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = DictGroupTypeEnumEnum.DictGroupTypeEnumEnumDeserializer.class)
public enum DictGroupTypeEnumEnum implements BaseEnum<DictGroupTypeEnumEnum, String>{

    FIELD_1("1", "字典"),

    FIELD_2("2", "枚举"); 

    public final String code;

    public final String desc;

DictGroupTypeEnumEnum(String code, String desc) {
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


    public static class DictGroupTypeEnumEnumDeserializer extends JsonDeserializer<DictGroupTypeEnumEnum>{

            @Override
            public DictGroupTypeEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (DictGroupTypeEnumEnum anEnum : DictGroupTypeEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
