package com.defaulttenant.soundbridges.domain.structure.apis.WeChatInterface; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class JumpWxaStructure {

    public String path;

    public String query;

    public String env_version;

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

    public String getEnv_version() {
        return env_version;
    } 

    public void setEnv_version(String env_version) {
        this.env_version = env_version; 
    } 

}
