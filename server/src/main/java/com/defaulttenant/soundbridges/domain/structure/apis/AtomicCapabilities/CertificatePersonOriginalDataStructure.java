package com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class CertificatePersonOriginalDataStructure {

    public String identifyCardNO;

    public String name;

    public String phoneNo;

    public String getIdentifyCardNO() {
        return identifyCardNO;
    } 

    public void setIdentifyCardNO(String identifyCardNO) {
        this.identifyCardNO = identifyCardNO; 
    } 

    public String getName() {
        return name;
    } 

    public void setName(String name) {
        this.name = name; 
    } 

    public String getPhoneNo() {
        return phoneNo;
    } 

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo; 
    } 

}
