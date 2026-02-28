package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8B561AB736CD1EC0FD80D47EA59865AF {

    public AnonymousStructure_43C27BE5280B50AE0FDA4EDC6AD34244 quickCate;

    public AnonymousStructure_43C27BE5280B50AE0FDA4EDC6AD34244 getQuickCate() {
        return quickCate;
    } 

    public void setQuickCate(AnonymousStructure_43C27BE5280B50AE0FDA4EDC6AD34244 quickCate) {
        this.quickCate = quickCate; 
    } 

}
