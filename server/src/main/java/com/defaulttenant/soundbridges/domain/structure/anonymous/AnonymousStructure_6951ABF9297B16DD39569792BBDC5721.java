package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_6951ABF9297B16DD39569792BBDC5721 {

    public AnonymousStructure_EE09012969D09ED34CED05CBAC2322A3 userModelSet;

    public AnonymousStructure_EE09012969D09ED34CED05CBAC2322A3 getUserModelSet() {
        return userModelSet;
    } 

    public void setUserModelSet(AnonymousStructure_EE09012969D09ED34CED05CBAC2322A3 userModelSet) {
        this.userModelSet = userModelSet; 
    } 

}
