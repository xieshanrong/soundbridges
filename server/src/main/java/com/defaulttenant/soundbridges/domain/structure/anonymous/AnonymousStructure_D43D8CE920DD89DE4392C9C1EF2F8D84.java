package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84 {

    public Long totalCount;

    public Long readCount;

    public Long getTotalCount() {
        return totalCount;
    } 

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount; 
    } 

    public Long getReadCount() {
        return readCount;
    } 

    public void setReadCount(Long readCount) {
        this.readCount = readCount; 
    } 

}
