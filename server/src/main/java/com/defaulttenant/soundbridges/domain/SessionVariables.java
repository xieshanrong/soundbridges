package com.defaulttenant.soundbridges.domain; 

import com.defaulttenant.soundbridges.domain.http.HttpRequest; 
import com.defaulttenant.soundbridges.domain.http.HttpResponse; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.io.Serializable; 
import java.util.HashMap; 
import java.util.Map; 
import java.util.Objects; 
import javax.validation.constraints.NotNull; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class SessionVariables implements Serializable{

    @NotNull
    public HttpRequest<String> httpRequest = new HttpRequest<>();

    @NotNull
    public HttpResponse<String> httpResponse = new HttpResponse<>();

    @NotNull
    public LCAPUser currentUser = new LCAPUser();

    @NotNull
    public Map<String, String> cacheInfor = new HashMap<>();

    private <Source, Target> Boolean equals(Source source, Target target) {
        return Objects.equals(source, target);
    } 

}
