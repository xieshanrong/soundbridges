package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import javax.annotation.Resource; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.Audio_urlStructure; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ContentStructure; 
import org.springframework.http.HttpMethod; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatCompletionsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatMessageStructure; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ApiReturnOfChatCompletionsStructure; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import java.math.BigDecimal; 

@Service
public class ChatCompletionsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public Object chatCompletions(String content, String audioRspUrl) {
        LambdaParamWrapper<String> contentWrapper = new LambdaParamWrapper<>(content);
        LambdaParamWrapper<ChatCompletionsBodyStructure> body = new LambdaParamWrapper<>(new ChatCompletionsBodyStructure());
        List<ChatMessageStructure> listMessages = new ArrayList<>();
        LambdaParamWrapper<Audio_urlStructure> audioUrl = new LambdaParamWrapper<>(new Audio_urlStructure());
        LambdaParamWrapper<List<ContentStructure>> contentList = new LambdaParamWrapper<>(new ArrayList<>());
        Object result = new Object();
        audioRspUrl = CommonFunctionUtil.replace(audioRspUrl, "http:", "https:"); 
        CommonFunctionUtil.add(listMessages, CommonFunctionUtil.newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "system"; 
    _bean1.content = ("你是一个有用的听障小助手，你的用户是听障人士，听障认识会给你语音，请你对语音进行评价，最好能提供有意义的专业意见，比方说，什么地方应该嘴巴长大点，发出来什么声音，请给出你对文字发音的理解，必要时可以在回复中带特定字的拼音和对应的口型来说明教学。"); 
} ));
        audioUrl.param.url = audioRspUrl; 

        CommonFunctionUtil.add(contentList.param, CommonFunctionUtil.newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.audio_url = audioUrl.param; 
    _bean1.type = "audio_url"; 
} ));
        CommonFunctionUtil.add(contentList.param, CommonFunctionUtil.newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.type = "text"; 
    _bean1.text = new StringBuilder().append(CommonFunctionUtil.toString("/chat 我这句话是在说：\"")).append(CommonFunctionUtil.toString(contentWrapper.param)).append(CommonFunctionUtil.toString("\"，请你点评一下我的发音怎么样，是否清晰，哪里需要改进一下。")).toString(); 
} ));
        CommonFunctionUtil.add(listMessages, CommonFunctionUtil.newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "user"; 
    _bean1.content = (contentList.param); 
} ));
        body.param.messages = listMessages; 
        body.param.max_tokens = 1000L; 
        body.param.temperature = new BigDecimal("0.2"); 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("评语接口入参：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(body.param))).toString()));
        result = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfChatCompletionsStructure>().setUrl(appAddr.getAddr().getOrDefault("chatCompletions", "") + "/v1/chat/completions").setOpenSsl(appAddr.getAddr().get("chatCompletions-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfChatCompletionsStructure.class)).getResult(), true, null); 
{
            Object _it0 = result;
            if (_it0 instanceof ApiReturnOfChatCompletionsStructure) {
            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("评语错误：")).append(CommonFunctionUtil.toString(((InterfaceError) result).errorMsg)).toString()));
            } else {
            } 

        } 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("评语接口返回：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(((Object) result)))).toString()));
        return result;
    } 

}
