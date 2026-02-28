package com.defaulttenant.soundbridges.domain.structure; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GetInviteeShadowingCompleteReturnStructure {

    public String code;

    public String msg;

    public List<GetInviteeShadowingCompleteDataStructure> getInviteeShadowingCompleteData = new ArrayList<>();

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

    public List<GetInviteeShadowingCompleteDataStructure> getGetInviteeShadowingCompleteData() {
        return getInviteeShadowingCompleteData;
    } 

    public void setGetInviteeShadowingCompleteData(List<GetInviteeShadowingCompleteDataStructure> getInviteeShadowingCompleteData) {
        this.getInviteeShadowingCompleteData = getInviteeShadowingCompleteData; 
    } 

}
