package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = EditCateTypeEnumEnum.EditCateTypeEnumEnumDeserializer.class)
public enum EditCateTypeEnumEnum implements BaseEnum<EditCateTypeEnumEnum, String>{

    FIELD_0("0", "创建材料名称"),

    FIELD_1("1", "创建材料内容"),

    FIELD_2("2", "展示材料"); 

    public final String code;

    public final String desc;

EditCateTypeEnumEnum(String code, String desc) {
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


    public static class EditCateTypeEnumEnumDeserializer extends JsonDeserializer<EditCateTypeEnumEnum>{

            @Override
            public EditCateTypeEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (EditCateTypeEnumEnum anEnum : EditCateTypeEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
