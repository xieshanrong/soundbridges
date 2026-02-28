package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.QuickReplyReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.QuickReplyRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ApiReturnOfChatCompletionsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatChoicesStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatCompletionsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.chatCompletions.ChatMessageStructure; 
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
public class QuickRepliesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public QuickReplyRspStructure quickReplies(QuickReplyReqStructure req) {
        LambdaParamWrapper<QuickReplyReqStructure> reqWrapper = new LambdaParamWrapper<>(req);
        LambdaParamWrapper<ChatCompletionsBodyStructure> body = new LambdaParamWrapper<>(new ChatCompletionsBodyStructure());
        List<ChatMessageStructure> listMessages = new ArrayList<>();
        Object rsp = new Object();
        List<ChatChoicesStructure> list = new ArrayList<>();
        ChatChoicesStructure head = new ChatChoicesStructure();
        QuickReplyRspStructure result = new QuickReplyRspStructure();
        Buildins.function().add(listMessages, Buildins.function().newWithInitiation(new ChatMessageStructure(), _bean1 -> {
    _bean1.role = "user"; 
    _bean1.content = (new StringBuilder().append(Buildins.function().toString("你是听障人士的智能通话助手，专注于替听障人士回复通话。根据电话那头说的：")).append(Buildins.function().toString(reqWrapper.param.content)).append(Buildins.function().toString("。为听障人士生成3条回复。要求：1、严格生成3条回复。2、每条回复不超过6个字（必须精确控制字数）。3、每条回复独立、语义完整、简洁、中性、友好。4、如果生成超长回复，请重新生成以确保字数合规。示例：'请放门口'、'我这会在家'、'感谢您的帮助'（每条均≤6个字）。")).toString()); 
} ));
        body.param.messages = listMessages; 
        body.param.max_tokens = 300L; 
        body.param.temperature = new BigDecimal("0.7"); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("快捷回复入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfChatCompletionsStructure>().setUrl(appAddr.getAddr().getOrDefault("chatCompletions", "") + "/v1/chat/completions").setOpenSsl(appAddr.getAddr().get("chatCompletions-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfChatCompletionsStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfChatCompletionsStructure) {
                list = ((ApiReturnOfChatCompletionsStructure) rsp).choices; 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    head = Buildins.function().listHead(list); 
                    result.content = head.message.content; 
                } else {
                } 

            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("快捷回复错误：")).append(Buildins.function().toString(((InterfaceError) rsp).errorMsg)).toString()));
            } else {
            } 

        } 
        return result;
    } 

}
