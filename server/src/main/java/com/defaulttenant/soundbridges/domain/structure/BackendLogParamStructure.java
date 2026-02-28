package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class BackendLogParamStructure {

    @Label("日志生成时间戳（Unix毫秒时间戳）")
    public Long logTime;

    @Label("客户端IP")
    public String clientIp = "120.232.74.17:7080";

    @Label("HTTP请求方法（GET/POST等）")
    public String reqMethod;

    @Label("请求路径，不包含查询参数（如 /api/v1/reward/claim ）")
    public String reqPath;

    @Label("完整请求URL，包含查询参数")
    public String url;

    @Label("协议版本（如 HTTP/1.1）")
    public String protocol = "http";

    @Label("链路追踪ID（一般使用sessionid或requestid）")
    public String traceId;

    @Label("接口响应时间（毫秒）")
    public Long responseTime;

    @Label("HTTP响应状态码")
    public Long statusCode;

    @Label("微服务名称")
    public String serviceName;

    @Label("业务错误码，成功可为空")
    public String errorCode;

    @Label("用户体系id（这里默认手机号）")
    public String userUniqueId;

    @Label("类型（默认rsa_phone_id)")
    public String userUniqueIdType = "rsa_phone_id";

    @Label("业务参数json的string")
    public String eventDataStr;

    public Long getLogTime() {
        return logTime;
    } 

    public void setLogTime(Long logTime) {
        this.logTime = logTime; 
    } 

    public String getClientIp() {
        return clientIp;
    } 

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp; 
    } 

    public String getReqMethod() {
        return reqMethod;
    } 

    public void setReqMethod(String reqMethod) {
        this.reqMethod = reqMethod; 
    } 

    public String getReqPath() {
        return reqPath;
    } 

    public void setReqPath(String reqPath) {
        this.reqPath = reqPath; 
    } 

    public String getUrl() {
        return url;
    } 

    public void setUrl(String url) {
        this.url = url; 
    } 

    public String getProtocol() {
        return protocol;
    } 

    public void setProtocol(String protocol) {
        this.protocol = protocol; 
    } 

    public String getTraceId() {
        return traceId;
    } 

    public void setTraceId(String traceId) {
        this.traceId = traceId; 
    } 

    public Long getResponseTime() {
        return responseTime;
    } 

    public void setResponseTime(Long responseTime) {
        this.responseTime = responseTime; 
    } 

    public Long getStatusCode() {
        return statusCode;
    } 

    public void setStatusCode(Long statusCode) {
        this.statusCode = statusCode; 
    } 

    public String getServiceName() {
        return serviceName;
    } 

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName; 
    } 

    public String getErrorCode() {
        return errorCode;
    } 

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode; 
    } 

    public String getUserUniqueId() {
        return userUniqueId;
    } 

    public void setUserUniqueId(String userUniqueId) {
        this.userUniqueId = userUniqueId; 
    } 

    public String getUserUniqueIdType() {
        return userUniqueIdType;
    } 

    public void setUserUniqueIdType(String userUniqueIdType) {
        this.userUniqueIdType = userUniqueIdType; 
    } 

    public String getEventDataStr() {
        return eventDataStr;
    } 

    public void setEventDataStr(String eventDataStr) {
        this.eventDataStr = eventDataStr; 
    } 

}
