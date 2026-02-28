package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DictItemListStructure {

    public Long groupCode;

    public Long groupId;

    public String itemCode;

    public String itemValue;

    public Long sort;

    public Long getGroupCode() {
        return groupCode;
    } 

    public void setGroupCode(Long groupCode) {
        this.groupCode = groupCode; 
    } 

    public Long getGroupId() {
        return groupId;
    } 

    public void setGroupId(Long groupId) {
        this.groupId = groupId; 
    } 

    public String getItemCode() {
        return itemCode;
    } 

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode; 
    } 

    public String getItemValue() {
        return itemValue;
    } 

    public void setItemValue(String itemValue) {
        this.itemValue = itemValue; 
    } 

    public Long getSort() {
        return sort;
    } 

    public void setSort(Long sort) {
        this.sort = sort; 
    } 

}
