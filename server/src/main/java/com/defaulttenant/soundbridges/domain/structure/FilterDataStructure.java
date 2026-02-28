package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.time.LocalDate; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class FilterDataStructure {

    @Label("产品")
    public String product;

    @Label("网络类型")
    public String network;

    @Label("开始日期")
    public LocalDate start;

    @Label("结束日期")
    public LocalDate end;

    @Label("区域")
    public String province;

    public String getProduct() {
        return product;
    } 

    public void setProduct(String product) {
        this.product = product; 
    } 

    public String getNetwork() {
        return network;
    } 

    public void setNetwork(String network) {
        this.network = network; 
    } 

    public LocalDate getStart() {
        return start;
    } 

    public void setStart(LocalDate start) {
        this.start = start; 
    } 

    public LocalDate getEnd() {
        return end;
    } 

    public void setEnd(LocalDate end) {
        this.end = end; 
    } 

    public String getProvince() {
        return province;
    } 

    public void setProvince(String province) {
        this.province = province; 
    } 

}
