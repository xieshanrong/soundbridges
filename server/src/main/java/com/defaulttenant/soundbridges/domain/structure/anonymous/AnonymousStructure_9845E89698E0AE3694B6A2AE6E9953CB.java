package com.defaulttenant.soundbridges.domain.structure.anonymous; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class AnonymousStructure_9845E89698E0AE3694B6A2AE6E9953CB {

    public List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> list = new ArrayList<>();

    public Long total;

    public List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> getList() {
        return list;
    } 

    public void setList(List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> list) {
        this.list = list; 
    } 

    public Long getTotal() {
        return total;
    } 

    public void setTotal(Long total) {
        this.total = total; 
    } 

}
