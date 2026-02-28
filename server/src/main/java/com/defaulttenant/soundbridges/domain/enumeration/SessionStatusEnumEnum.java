package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = SessionStatusEnumEnum.SessionStatusEnumEnumDeserializer.class)
public enum SessionStatusEnumEnum implements BaseEnum<SessionStatusEnumEnum, String>{

    FIELD_0("0", "我听前"),

    FIELD_1("1", "我听中"),

    FIELD_2("2", "我听后、我说前"),

    FIELD_3("3", "我说中"),

    FIELD_4("4", "我说后"); 

    public final String code;

    public final String desc;

SessionStatusEnumEnum(String code, String desc) {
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


    public static class SessionStatusEnumEnumDeserializer extends JsonDeserializer<SessionStatusEnumEnum>{

            @Override
            public SessionStatusEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (SessionStatusEnumEnum anEnum : SessionStatusEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
