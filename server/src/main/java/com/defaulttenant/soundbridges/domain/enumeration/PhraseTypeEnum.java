package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = PhraseTypeEnum.PhraseTypeEnumDeserializer.class)
public enum PhraseTypeEnum implements BaseEnum<PhraseTypeEnum, String>{

    FIELD_0("0", "生活"),

    FIELD_1("1", "工作"),

    FIELD_2("2", "地理"),

    FIELD_3("3", "科技"),

    FIELD_4("4", "旅游"),

    FIELD_5("5", "历史"),

    FIELD_6("6", "植物"),

    FIELD_7("7", "音乐"),

    FIELD_8("8", "动物"),

    FIELD_9("9", "人物"),

    FIELD_10("10", "果蔬"),

    FIELD_11("11", "体育"); 

    public final String code;

    public final String desc;

PhraseTypeEnum(String code, String desc) {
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


    public static class PhraseTypeEnumDeserializer extends JsonDeserializer<PhraseTypeEnum>{

            @Override
            public PhraseTypeEnum deserialize(JsonParser p, DeserializationContext ctxt) {
                String code;
                try {
                    code = p.getValueAsString(); 
                } catch (Exception e) {
                    return null;
                } 
                for (PhraseTypeEnum anEnum : PhraseTypeEnum.values()) {
                    if (anEnum.getCode().toString().equals(code)) {
                        return anEnum;
                    } 

                } 
                return null;
            } 

    }


}
