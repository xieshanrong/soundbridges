package com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc; 

import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 
import java.util.ArrayList; 
import java.util.List; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class ApiReturnOfResultDescStructure {

    public String id = "";

    public String object = "";

    public String created = "";

    public String model = "";

    public List<AudioDesc_resp_choicesStructure> choices = new ArrayList<>();

    public AudioDesc_resp_usageStructure usage;

    public Long prefill_time;

    public List<Long> decode_time_arr = new ArrayList<>();

    public String getId() {
        return id;
    } 

    public void setId(String id) {
        this.id = id; 
    } 

    public String getObject() {
        return object;
    } 

    public void setObject(String object) {
        this.object = object; 
    } 

    public String getCreated() {
        return created;
    } 

    public void setCreated(String created) {
        this.created = created; 
    } 

    public String getModel() {
        return model;
    } 

    public void setModel(String model) {
        this.model = model; 
    } 

    public List<AudioDesc_resp_choicesStructure> getChoices() {
        return choices;
    } 

    public void setChoices(List<AudioDesc_resp_choicesStructure> choices) {
        this.choices = choices; 
    } 

    public AudioDesc_resp_usageStructure getUsage() {
        return usage;
    } 

    public void setUsage(AudioDesc_resp_usageStructure usage) {
        this.usage = usage; 
    } 

    public Long getPrefill_time() {
        return prefill_time;
    } 

    public void setPrefill_time(Long prefill_time) {
        this.prefill_time = prefill_time; 
    } 

    public List<Long> getDecode_time_arr() {
        return decode_time_arr;
    } 

    public void setDecode_time_arr(List<Long> decode_time_arr) {
        this.decode_time_arr = decode_time_arr; 
    } 

}
