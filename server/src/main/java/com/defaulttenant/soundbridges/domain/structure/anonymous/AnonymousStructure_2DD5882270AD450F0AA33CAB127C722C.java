package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C {

    public AnonymousStructure_17150A274030F4EBA786476EFFFEA057 materialRecordFrequency;

    public AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D novelContent;

    public AnonymousStructure_17150A274030F4EBA786476EFFFEA057 getMaterialRecordFrequency() {
        return materialRecordFrequency;
    } 

    public void setMaterialRecordFrequency(AnonymousStructure_17150A274030F4EBA786476EFFFEA057 materialRecordFrequency) {
        this.materialRecordFrequency = materialRecordFrequency; 
    } 

    public AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D getNovelContent() {
        return novelContent;
    } 

    public void setNovelContent(AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D novelContent) {
        this.novelContent = novelContent; 
    } 

}
