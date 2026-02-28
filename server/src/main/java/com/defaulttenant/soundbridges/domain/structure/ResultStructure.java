package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ResultStructure {

    @Label("0代表成功，1代表失败")
    public Long code;

    @Label("错误信息")
    public String msg;

    @Label("手机号码，给全局变量使用")
    public String phone;

    @Label("登录标识")
    public String loginType;

    @Label("用户id")
    public String userId;

    @Label("用户账号")
    public String userAccout;

    @Label("用户姓名")
    public String userName;

    @Label("角色ID")
    public Long roleId;

    @Label("登录id标识，区别登录组件回调地址")
    public String loginId;

    public WxLoginParamStructure wxParam;

    public Long getCode() {
        return code;
    } 

    public void setCode(Long code) {
        this.code = code; 
    } 

    public String getMsg() {
        return msg;
    } 

    public void setMsg(String msg) {
        this.msg = msg; 
    } 

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone; 
    } 

    public String getLoginType() {
        return loginType;
    } 

    public void setLoginType(String loginType) {
        this.loginType = loginType; 
    } 

    public String getUserId() {
        return userId;
    } 

    public void setUserId(String userId) {
        this.userId = userId; 
    } 

    public String getUserAccout() {
        return userAccout;
    } 

    public void setUserAccout(String userAccout) {
        this.userAccout = userAccout; 
    } 

    public String getUserName() {
        return userName;
    } 

    public void setUserName(String userName) {
        this.userName = userName; 
    } 

    public Long getRoleId() {
        return roleId;
    } 

    public void setRoleId(Long roleId) {
        this.roleId = roleId; 
    } 

    public String getLoginId() {
        return loginId;
    } 

    public void setLoginId(String loginId) {
        this.loginId = loginId; 
    } 

    public WxLoginParamStructure getWxParam() {
        return wxParam;
    } 

    public void setWxParam(WxLoginParamStructure wxParam) {
        this.wxParam = wxParam; 
    } 

}
