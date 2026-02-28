package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ResourceTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ApiReturnOfChatCompletionsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.Audio_urlStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatCompletionsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatMessageStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ContentStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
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
public class NewCopyPictureAndVideoAnalysisCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfChatCompletionsStructure newCopyPictureAndVideoAnalysis(ResourceTypeEnum type, String url) {
        ChatCompletionsBodyStructure body = new ChatCompletionsBodyStructure();
        List<ChatMessageStructure> listMessages = new ArrayList<>();
        LambdaParamWrapper<Audio_urlStructure> resourceUrl = new LambdaParamWrapper<>(new Audio_urlStructure());
        LambdaParamWrapper<List<ContentStructure>> contentList = new LambdaParamWrapper<>(new ArrayList<>());
        ApiReturnOfChatCompletionsStructure result = new ApiReturnOfChatCompletionsStructure();
        url = Buildins.function().replace(url, "http:", "https:"); 
        Buildins.function().add(listMessages, Buildins.function().newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "system"; 
    _bean1.content = ("You are a helpful assistant."); 
} ));
        resourceUrl.param.url = url; 

{
            ResourceTypeEnum _it0 = type;
            if (Buildins.function().equals(_it0, ResourceTypeEnum.FIELD_0)) {
                Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.type = "video_url"; 
    _bean1.video_url = resourceUrl.param; 
} ));
                Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.text = "请分析这个视频的内容和主要场景"; 
    _bean1.type = "text"; 
} ));
            } else if (Buildins.function().equals(_it0, ResourceTypeEnum.FIELD_1)) {
                Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.type = "image_url"; 
    _bean1.image_url = resourceUrl.param; 
} ));
                Buildins.function().add(contentList.param, Buildins.function().newWithInitiation(new ContentStructure(), _bean1 -> {
    _bean1.text = "What is the text in the image？"; 
    _bean1.type = "text"; 
} ));
            } else {
            } 

        } 
        Buildins.function().add(listMessages, Buildins.function().newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "user"; 
    _bean1.content = (contentList.param); 
} ));
        body.messages = listMessages; 
        body.temperature = new BigDecimal("0.7"); 
        body.max_tokens = 500L; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("图片视频分析入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfChatCompletionsStructure>().setUrl(appAddr.getAddr().getOrDefault("chatCompletions", "") + "/v1/chat/completions").setOpenSsl(appAddr.getAddr().get("chatCompletions-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfChatCompletionsStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("图片视频分析返回结果：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
