package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = VideoStatusEnumEnum.VideoStatusEnumEnumDeserializer.class)
public enum VideoStatusEnumEnum implements BaseEnum<VideoStatusEnumEnum, String>{

    FIELD_0("0", "录制前"),

    FIELD_1("1", "录制中"),

    FIELD_2("2", "录制暂停"),

    FIELD_3("3", "录制结束"),

    FIELD_4("4", "录制播放"); 

    public final String code;

    public final String desc;

VideoStatusEnumEnum(String code, String desc) {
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


    public static class VideoStatusEnumEnumDeserializer extends JsonDeserializer<VideoStatusEnumEnum>{

            @Override
            public VideoStatusEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (VideoStatusEnumEnum anEnum : VideoStatusEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
