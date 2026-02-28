package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = TabKeyEnumEnum.TabKeyEnumEnumDeserializer.class)
public enum TabKeyEnumEnum implements BaseEnum<TabKeyEnumEnum, String>{

    FIELD_0("0", "初始态"),

    FIELD_1("1", "按住说话态"),

    FIELD_2("2", "上划取消态"),

    FIELD_3("3", "更多"),

    FIELD_4("4", "打开输入键盘"); 

    public final String code;

    public final String desc;

TabKeyEnumEnum(String code, String desc) {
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


    public static class TabKeyEnumEnumDeserializer extends JsonDeserializer<TabKeyEnumEnum>{

            @Override
            public TabKeyEnumEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (TabKeyEnumEnum anEnum : TabKeyEnumEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
