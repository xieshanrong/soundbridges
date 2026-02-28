package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ConfigActivityResourceCollectionListStructure {

    @Label("奖励配置")
    public ActivityResourceAllocationEntity activityResourceCollection;

    @Label("奖励已配置列表")
    public List<SoundMaterialConfigListStructure> soundMaterialConfigList = new ArrayList<>();

    public ActivityResourceAllocationEntity getActivityResourceCollection() {
        return activityResourceCollection;
    } 

    public void setActivityResourceCollection(ActivityResourceAllocationEntity activityResourceCollection) {
        this.activityResourceCollection = activityResourceCollection; 
    } 

    public List<SoundMaterialConfigListStructure> getSoundMaterialConfigList() {
        return soundMaterialConfigList;
    } 

    public void setSoundMaterialConfigList(List<SoundMaterialConfigListStructure> soundMaterialConfigList) {
        this.soundMaterialConfigList = soundMaterialConfigList; 
    } 

}
