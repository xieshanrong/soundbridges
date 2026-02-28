package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ApiReturnOfChatCompletionsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.Audio_urlStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatCompletionsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatMessageStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ContentStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class ChatCompletionsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfChatCompletionsStructure chatCompletions(String content, String audioRspUrl, String text, String scorce) {
        LambdaParamWrapper<String> contentWrapper = new LambdaParamWrapper<>(content);
        LambdaParamWrapper<String> textWrapper = new LambdaParamWrapper<>(text);
        LambdaParamWrapper<String> scorceWrapper = new LambdaParamWrapper<>(scorce);
        LambdaParamWrapper<ChatCompletionsBodyStructure> body = new LambdaParamWrapper<>(new ChatCompletionsBodyStructure());
        List<ChatMessageStructure> listMessages = new ArrayList<>();
        LambdaParamWrapper<Audio_urlStructure> audioUrl = new LambdaParamWrapper<>(new Audio_urlStructure());
        LambdaParamWrapper<List<ContentStructure>> contentList = new LambdaParamWrapper<>(new ArrayList<>());
        Object rsp = new Object();
        ApiReturnOfChatCompletionsStructure result = new ApiReturnOfChatCompletionsStructure();
        audioRspUrl = Buildins.function().replace(audioRspUrl, "http:", "https:"); 
        Buildins.function().add(listMessages, Buildins.function().newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "system"; 
    _bean1.content = ("你是一个有用的听障小助手，你的用户是听障人士，听障人士会给你语音，请你对语音进行评价，最好能提供有意义的专业意见，比方说，发出来什么声音，请给出你对文字发音的理解，必要时可以在回复中带特定字的拼音和对应的口型来说明教学。"); 
} ));
        audioUrl.param.url = audioRspUrl; 

        Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.audio_url = audioUrl.param; 
    _bean1.type = "audio_url"; 
} ));
        Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.type = "text"; 
    _bean1.text = new StringBuilder().append(Buildins.function().toString("/chat 我这句话是在说：\"")).append(Buildins.function().toString(contentWrapper.param)).append(Buildins.function().toString("\"，ASR 结果是\"")).append(Buildins.function().toString(textWrapper.param)).append(Buildins.function().toString("\"，评分是 \"")).append(Buildins.function().toString(scorceWrapper.param)).append(Buildins.function().toString("\"，请根据 ASR 结果和 label 差异给出评语")).toString(); 
} ));
        Buildins.function().add(listMessages, Buildins.function().newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "user"; 
    _bean1.content = (contentList.param); 
} ));
        body.param.messages = listMessages; 
        body.param.max_tokens = 1000L; 
        body.param.temperature = new BigDecimal("0.2"); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("评语接口入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfChatCompletionsStructure>().setUrl(appAddr.getAddr().getOrDefault("chatCompletions", "") + "/v1/chat/completions").setOpenSsl(appAddr.getAddr().get("chatCompletions-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfChatCompletionsStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfChatCompletionsStructure) {
                result = (ApiReturnOfChatCompletionsStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("评语错误：")).append(Buildins.function().toString(((InterfaceError) rsp).errorMsg)).toString()));
            } else {
            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("评语接口返回结果：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
