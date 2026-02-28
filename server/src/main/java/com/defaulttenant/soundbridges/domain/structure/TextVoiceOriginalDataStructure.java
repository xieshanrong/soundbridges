package com.defaulttenant.soundbridges.domain.structure; 

import com.defaulttenant.soundbridges.annotation.Label; 
import com.fasterxml.jackson.annotation.JsonAutoDetect; 
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility; 

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class TextVoiceOriginalDataStructure {

    @Label("文字转语音结果 SUCCESS FAIL")
    public String result;

    @Label("语音内容，当结果为成功时携带，按照请求的语音编码格式要求生成，并进行base64编码。内容长度不超过3950000字节。")
    public String voice;

    public String getResult() {
        return result;
    } 

    public void setResult(String result) {
        this.result = result; 
    } 

    public String getVoice() {
        return voice;
    } 

    public void setVoice(String voice) {
        this.voice = voice; 
    } 

}
