package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ActionRecordParamStructure {

    @Label("操作类型")
    public ActionRecordTypeEnumEnum type;

    @Label("用户id")
    public String userId;

    @Label("操作内容")
    public String logContent;

    public ActionRecordTypeEnumEnum getType() {
        return type;
    } 

    public void setType(ActionRecordTypeEnumEnum type) {
        this.type = type; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getLogContent() {
        return logContent;
    } 

    public void setLogContent(String logContent) {
        this.logContent = logContent; 
    } 

}
