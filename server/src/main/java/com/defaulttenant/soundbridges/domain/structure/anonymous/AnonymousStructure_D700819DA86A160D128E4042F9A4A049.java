package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D700819DA86A160D128E4042F9A4A049 {

    public Long id;

    public String functionId;

    public String functionName;

    public Long getId() {
        return id;
    } 

    public void setId(Long id) {
        this.id = id; 
    } 

    public String getFunctionId() {
        return functionId;
    } 

    public void setFunctionId(String functionId) {
        this.functionId = functionId; 
    } 

    public String getFunctionName() {
        return functionName;
    } 

    public void setFunctionName(String functionName) {
        this.functionName = functionName; 
    } 

}
