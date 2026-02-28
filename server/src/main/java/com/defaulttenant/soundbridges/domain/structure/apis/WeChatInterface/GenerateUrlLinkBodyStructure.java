package com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class GenerateUrlLinkBodyStructure {

    public String path;

    public String query;

    public Long expire_type;

    public Long expire_time;

    public Long expire_interval;

    public String env_version;

    public CloudBaseStructure cloud_base;

    public String getPath() {
        return path;
    } 

    public void setPath(String path) {
        this.path = path; 
    } 

    public String getQuery() {
        return query;
    } 

    public void setQuery(String query) {
        this.query = query; 
    } 

    public Long getExpire_type() {
        return expire_type;
    } 

    public void setExpire_type(Long expire_type) {
        this.expire_type = expire_type; 
    } 

    public Long getExpire_time() {
        return expire_time;
    } 

    public void setExpire_time(Long expire_time) {
        this.expire_time = expire_time; 
    } 

    public Long getExpire_interval() {
        return expire_interval;
    } 

    public void setExpire_interval(Long expire_interval) {
        this.expire_interval = expire_interval; 
    } 

    public String getEnv_version() {
        return env_version;
    } 

    public void setEnv_version(String env_version) {
        this.env_version = env_version; 
    } 

    public CloudBaseStructure getCloud_base() {
        return cloud_base;
    } 

    public void setCloud_base(CloudBaseStructure cloud_base) {
        this.cloud_base = cloud_base; 
    } 

}
