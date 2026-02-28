package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_F694BB091B1C0A9F27183BA09B643903 {

    public String privacyAgreement;

    public String userAgent;

    public String privacyAbstract;

    public String personalInformationList;

    public String thirdPartyInformationList;

    public String childrenPrivacy;

    public String getPrivacyAgreement() {
        return privacyAgreement;
    } 

    public void setPrivacyAgreement(String privacyAgreement) {
        this.privacyAgreement = privacyAgreement; 
    } 

    public String getUserAgent() {
        return userAgent;
    } 

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent; 
    } 

    public String getPrivacyAbstract() {
        return privacyAbstract;
    } 

    public void setPrivacyAbstract(String privacyAbstract) {
        this.privacyAbstract = privacyAbstract; 
    } 

    public String getPersonalInformationList() {
        return personalInformationList;
    } 

    public void setPersonalInformationList(String personalInformationList) {
        this.personalInformationList = personalInformationList; 
    } 

    public String getThirdPartyInformationList() {
        return thirdPartyInformationList;
    } 

    public void setThirdPartyInformationList(String thirdPartyInformationList) {
        this.thirdPartyInformationList = thirdPartyInformationList; 
    } 

    public String getChildrenPrivacy() {
        return childrenPrivacy;
    } 

    public void setChildrenPrivacy(String childrenPrivacy) {
        this.childrenPrivacy = childrenPrivacy; 
    } 

}
