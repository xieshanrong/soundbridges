package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FollowProgressResultsStructure {

    @Label("编码")
    public String code;

    @Label("消息")
    public String msg;

    @Label("跟读进度结果对象数据")
    public FollowProgressResultsDataStructure followProgressResultsData;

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

    public FollowProgressResultsDataStructure getFollowProgressResultsData() {
        return followProgressResultsData;
    } 

    public void setFollowProgressResultsData(FollowProgressResultsDataStructure followProgressResultsData) {
        this.followProgressResultsData = followProgressResultsData; 
    } 

}
