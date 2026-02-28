package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = ActicityStatisticsTypeEnum.ActicityStatisticsTypeEnumDeserializer.class)
public enum ActicityStatisticsTypeEnum implements BaseEnum<ActicityStatisticsTypeEnum, String>{

    FIELD_hour("hour", "按小时统计"),

    FIELD_day("day", "按天统计"); 

    public final String code;

    public final String desc;

ActicityStatisticsTypeEnum(String code, String desc) {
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


    public static class ActicityStatisticsTypeEnumDeserializer extends JsonDeserializer<ActicityStatisticsTypeEnum>{

            @Override
            public ActicityStatisticsTypeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (ActicityStatisticsTypeEnum anEnum : ActicityStatisticsTypeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
