package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.BannerConfigEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_5297D3E0DEB09EB344F264F952300A85 {

    public BannerConfigEntity bannerConfig;

    public BannerConfigEntity getBannerConfig() {
        return bannerConfig;
    } 

    public void setBannerConfig(BannerConfigEntity bannerConfig) {
        this.bannerConfig = bannerConfig; 
    } 

}
