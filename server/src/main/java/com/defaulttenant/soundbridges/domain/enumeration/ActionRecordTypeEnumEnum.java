package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.core.JsonParser; 

@JsonDeserialize(using = ActionRecordTypeEnumEnum.ActionRecordTypeEnumEnumDeserializer.class)
public enum ActionRecordTypeEnumEnum implements BaseEnum<ActionRecordTypeEnumEnum, String>{

    FIELD_0("0", "新增"),

    FIELD_1("1", "删除"),

    FIELD_2("2", "修改"),

    FIELD_3("3", "查询"),

    FIELD_4("4", "上传"),

    FIELD_5("5", "下载"),

    FIELD_6("6", "登录"),; 

    public final String code;

    public final String desc;

ActionRecordTypeEnumEnum(String code, String desc) {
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


    public static class ActionRecordTypeEnumEnumDeserializer extends JsonDeserializer<ActionRecordTypeEnumEnum>{

            @Override
            public ActionRecordTypeEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (ActionRecordTypeEnumEnum anEnum : ActionRecordTypeEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
