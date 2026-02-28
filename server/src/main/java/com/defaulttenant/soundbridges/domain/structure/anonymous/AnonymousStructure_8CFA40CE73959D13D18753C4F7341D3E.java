package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E {

    public QrCodeShareEntity qrCodeShare;

    public QrCodeShareEntity getQrCodeShare() {
        return qrCodeShare;
    } 

    public void setQrCodeShare(QrCodeShareEntity qrCodeShare) {
        this.qrCodeShare = qrCodeShare; 
    } 

}
