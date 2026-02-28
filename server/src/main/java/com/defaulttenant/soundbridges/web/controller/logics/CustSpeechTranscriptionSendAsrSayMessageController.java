package com.defaulttenant.soundbridges.web.controller.logics; 

import com.cola.custSpeechTranscription.cust.CustChatConApi; 
import com.defaulttenant.soundbridges.domain.ui.Error; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.ApiReturn; 
import com.defaulttenant.soundbridges.web.controller.logics.dto.CustSpeechTranscriptionSendAsrSayMessageControllerDto; 
import com.google.common.collect.Lists; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
public class CustSpeechTranscriptionSendAsrSayMessageController {

    @Autowired
    private CustChatConApi custChatConApi;

    @PostMapping("/api/custSpeechTranscription/sendAsrSayMessage")
    public ApiReturn<Object> sendAsrSayMessage(@RequestBody CustSpeechTranscriptionSendAsrSayMessageControllerDto body) throws Exception {
        return ApiReturn.of(LogicCallUtils.callWithError(() -> custChatConApi.nasl$$enhance$$sendAsrSayMessage(body.getRequest()), false, "", Lists.newArrayList(Error.class)));
    } 

}
