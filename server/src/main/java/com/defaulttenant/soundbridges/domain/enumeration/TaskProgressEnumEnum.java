package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = TaskProgressEnumEnum.TaskProgressEnumEnumDeserializer.class)
public enum TaskProgressEnumEnum implements BaseEnum<TaskProgressEnumEnum, Long>{

    FIELD_0(0L, "未完成"),

    FIELD_2(2L, "已完成"); 

    public final Long code;

    public final String desc;

TaskProgressEnumEnum(Long code, String desc) {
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


    public static class TaskProgressEnumEnumDeserializer extends JsonDeserializer<TaskProgressEnumEnum>{

            @Override
            public TaskProgressEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (TaskProgressEnumEnum anEnum : TaskProgressEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
