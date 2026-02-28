package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.SessionContentEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_76A071743072FD46E866EFAFF39BA716 {

    public SessionContentEntity sessionContent;

    public AnonymousStructure_73CD34DE0AC6EF94557B8E3B1264A1B7 faceToFaceSession;

    public SessionContentEntity getSessionContent() {
        return sessionContent;
    } 

    public void setSessionContent(SessionContentEntity sessionContent) {
        this.sessionContent = sessionContent; 
    } 

    public AnonymousStructure_73CD34DE0AC6EF94557B8E3B1264A1B7 getFaceToFaceSession() {
        return faceToFaceSession;
    } 

    public void setFaceToFaceSession(AnonymousStructure_73CD34DE0AC6EF94557B8E3B1264A1B7 faceToFaceSession) {
        this.faceToFaceSession = faceToFaceSession; 
    } 

}
