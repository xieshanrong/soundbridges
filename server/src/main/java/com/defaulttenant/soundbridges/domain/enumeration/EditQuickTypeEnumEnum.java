package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = EditQuickTypeEnumEnum.EditQuickTypeEnumEnumDeserializer.class)
public enum EditQuickTypeEnumEnum implements BaseEnum<EditQuickTypeEnumEnum, String>{

    FIELD_0("0", "展示创建分组"),

    FIELD_1("1", "展示创建短语"),

    FIELD_2("2", "编辑分组名"),

    FIELD_3("3", "编辑短语"); 

    public final String code;

    public final String desc;

EditQuickTypeEnumEnum(String code, String desc) {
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


    public static class EditQuickTypeEnumEnumDeserializer extends JsonDeserializer<EditQuickTypeEnumEnum>{

            @Override
            public EditQuickTypeEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (EditQuickTypeEnumEnum anEnum : EditQuickTypeEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
