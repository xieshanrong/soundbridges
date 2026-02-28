package com.defaulttenant.soundbridges.web.controller.logics.dto; 


public class GetBlessingRecordsPageDataCustomizeControllerDto {

    public Long size;

    public Long page;

    public Long blessingRecordId;

    public Long getSize() {
        return size;
    } 

    public void setSize(Long size) {
        this.size = size; 
    } 

    public Long getPage() {
        return page;
    } 

    public void setPage(Long page) {
        this.page = page; 
    } 

    public Long getBlessingRecordId() {
        return blessingRecordId;
    } 

    public void setBlessingRecordId(Long blessingRecordId) {
        this.blessingRecordId = blessingRecordId; 
    } 

}
