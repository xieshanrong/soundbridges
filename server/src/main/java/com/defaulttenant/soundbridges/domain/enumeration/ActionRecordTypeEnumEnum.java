package com.defaulttenant.soundbridges.domain.enumeration; 

import com.fasterxml.jackson.annotation.JsonValue; 
import com.fasterxml.jackson.core.JsonParser; 
import com.fasterxml.jackson.databind.DeserializationContext; 
import com.fasterxml.jackson.databind.JsonDeserializer; 
import com.fasterxml.jackson.databind.annotation.JsonDeserialize; 
import com.netease.codewave.nasl.java.definition.enumeration.BaseEnum; 

@JsonDeserialize(using = ActionRecordTypeEnumEnum.ActionRecordTypeEnumEnumDeserializer.class)
public enum ActionRecordTypeEnumEnum implements BaseEnum<ActionRecordTypeEnumEnum, String>{

    FIELD_0("0", "新增"),

    FIELD_1("1", "删除"),

    FIELD_2("2", "修改"),

    FIELD_3("3", "查询"),

    FIELD_4("4", "上传"),

    FIELD_5("5", "下载"),

    FIELD_6("6", "登录"),

    FIELD_7("7", "游客登录"),

    FIELD_8("8", "视频录制管理-获取地址URL操作"),

    FIELD_9("9", "视频录制管理-导出数据"),

    FIELD_10("10", "登录用户"),

    FIELD_11("11", "登录页面跳转操作"),

    FIELD_12("12", "index页面初始化操作"),

    FIELD_13("13", "退出"),

    FIELD_14("14", "首页"),

    FIELD_15("15", "面对面功能分享(分享二维码)"),

    FIELD_16("16", "面对面功能分享(扫码分享)"),

    FIELD_17("17", "视频录制管理-获取跟读记录操作"),

    FIELD_18("18", "面对面访问"),

    FIELD_19("19", "通话访问"); 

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
