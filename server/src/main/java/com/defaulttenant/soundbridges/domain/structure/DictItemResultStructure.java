package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DictItemResultStructure {

    @Label("编码")
    public String code;

    @Label("信息")
    public String msg;

    @Label("字典数据集")
    public List<DictItemListStructure> dictitemList = new ArrayList<>();

    public String getCode() {
        return code;
    } 

    public void setCode(String code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public List<DictItemListStructure> getDictitemList() {
        return dictitemList;
    } 

    public void setDictitemList(List<DictItemListStructure> dictitemList) {
        this.dictitemList = dictitemList; 
    } 

}
