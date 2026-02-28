package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5 {

    public String taskText;

    public String taskCode;

    public Long sortOrder;

    public String groupTitle;

    public String getTaskText() {
        return taskText;
    } 

    public void setTaskText(String taskText) {
        this.taskText = taskText; 
    } 

    public String getTaskCode() {
        return taskCode;
    } 

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode; 
    } 

    public Long getSortOrder() {
        return sortOrder;
    } 

    public void setSortOrder(Long sortOrder) {
        this.sortOrder = sortOrder; 
    } 

    public String getGroupTitle() {
        return groupTitle;
    } 

    public void setGroupTitle(String groupTitle) {
        this.groupTitle = groupTitle; 
    } 

}
