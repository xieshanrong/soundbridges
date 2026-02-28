package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = MaterTypeEnum.MaterTypeEnumDeserializer.class)
public enum MaterTypeEnum implements BaseEnum<MaterTypeEnum, String>{

    FIELD_0("0", "课文跟读"),

    FIELD_1("1", "拼读训练"),

    FIELD_2("2", "日常用语"),

    FIELD_3("3", "日常描述"),

    FIELD_4("4", "小说跟读"),

    FIELD_5("5", "残运会用语"),

    FIELD_6("6", "自定义用语"),

    FIELD_7("7", "活动材料"),

    FIELD_8("8", "活动动态材料"),

    FIELD_9("9", "新春祝福语"),

    FIELD_10("10", "新春活动20句"); 

    public final String code;

    public final String desc;

MaterTypeEnum(String code, String desc) {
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


    public static class MaterTypeEnumDeserializer extends JsonDeserializer<MaterTypeEnum>{

            @Override
            public MaterTypeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (MaterTypeEnum anEnum : MaterTypeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
