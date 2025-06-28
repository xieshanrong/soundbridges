package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_755C4BB2E990BE4BACD3C49B96FE0DA6 {

    public AnonymousStructure_B839FB3CE3491917389D171CBA0769D5 lCAPResource;

    public AnonymousStructure_B839FB3CE3491917389D171CBA0769D5 getLCAPResource() {
        return lCAPResource;
    } 

    public void setLCAPResource(AnonymousStructure_B839FB3CE3491917389D171CBA0769D5 lCAPResource) {
        this.lCAPResource = lCAPResource; 
    } 

}
