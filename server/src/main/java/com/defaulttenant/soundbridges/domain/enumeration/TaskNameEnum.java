package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = TaskNameEnum.TaskNameEnumDeserializer.class)
public enum TaskNameEnum implements BaseEnum<TaskNameEnum, String>{

    FIELD_3277388239443968("3277388239443968", "任务-20句"),

    FIELD_3277388584187904("3277388584187904", "任务-70句"),

    FIELD_3277388826089472("3277388826089472", "任务-170句"),

    FIELD_3277389330462720("3277389330462720", "任务二"); 

    public final String code;

    public final String desc;

TaskNameEnum(String code, String desc) {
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


    public static class TaskNameEnumDeserializer extends JsonDeserializer<TaskNameEnum>{

            @Override
            public TaskNameEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (TaskNameEnum anEnum : TaskNameEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
