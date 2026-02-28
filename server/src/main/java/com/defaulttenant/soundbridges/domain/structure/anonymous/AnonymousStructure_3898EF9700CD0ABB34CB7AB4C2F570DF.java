package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF {

    public AnonymousStructure_217FF55CC324435D0854B4C9F2E08D12 sysDictGroup;

    public AnonymousStructure_217FF55CC324435D0854B4C9F2E08D12 getSysDictGroup() {
        return sysDictGroup;
    } 

    public void setSysDictGroup(AnonymousStructure_217FF55CC324435D0854B4C9F2E08D12 sysDictGroup) {
        this.sysDictGroup = sysDictGroup; 
    } 

}
