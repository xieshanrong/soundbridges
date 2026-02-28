package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.FaceToFaceSessionEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_855F2DE2E247981BC4E40EC484578318 {

    public FaceToFaceSessionEntity faceToFaceSession;

    public FaceToFaceSessionEntity getFaceToFaceSession() {
        return faceToFaceSession;
    } 

    public void setFaceToFaceSession(FaceToFaceSessionEntity faceToFaceSession) {
        this.faceToFaceSession = faceToFaceSession; 
    } 

}
