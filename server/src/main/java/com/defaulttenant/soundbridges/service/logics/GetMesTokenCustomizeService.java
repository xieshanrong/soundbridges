package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MessageTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.MesTokenRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.MesTokenVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.AddBlankAccessTokenRspDataStructure; 
import com.defaulttenant.soundbridges.repository.GetMesTokenCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MessageTokenEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMesTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetMesTokenCustomizeServiceMapper getMesTokenCustomizeServiceMapper;

    @Autowired
    private GetAccessTokenMiddleCustomizeService getAccessTokenMiddleCustomizeService;

    @Autowired
    private GetAccessTokenCustomizeService getAccessTokenCustomizeService;

    @Autowired
    private MessageTokenEntityService messageTokenEntityService;

    public MesTokenRspStructure getMesToken(MesTokenVoStructure vo) {
        LambdaParamWrapper<MesTokenVoStructure> voWrapper = new LambdaParamWrapper<>(vo);
        List<MessageTokenEntity> tokenList = new ArrayList<>();
        ZonedDateTime nowTime = ZonedDateTime.now();
        MessageTokenEntity head = new MessageTokenEntity();
        AddBlankAccessTokenRspDataStructure tokenRsp = new AddBlankAccessTokenRspDataStructure();
        LambdaParamWrapper<String> token = new LambdaParamWrapper<>("");
        MesTokenRspStructure result = new MesTokenRspStructure();
        tokenList = Buildins.function().listTransform(getMesTokenCustomizeServiceMapper.getAnonymousStructure_CA19668DF905895A2D15393D5D4D7D26(voWrapper.param), (item) -> item.messageToken); 
        if ((Buildins.function().length(tokenList).compareTo(0L) > 0)) {
            nowTime = Buildins.function().currDateTime("global"); 
            head = Buildins.function().get(tokenList, 0L); 
            if ((nowTime.compareTo(head.expireTime) < 0)) {
                result.token = head.mesToken; 
            } else {
{
                    String _it0 = voWrapper.param.type;
                    if (Buildins.function().equals(_it0, "middleNum")) {
                        tokenRsp = getAccessTokenMiddleCustomizeService.getAccessTokenMiddle(); 
                    } else {
                        tokenRsp = getAccessTokenCustomizeService.getAccessToken(); 
                    } 

                } 
                if ((Buildins.function().equals(tokenRsp.code, "0"))) {
                    token.param = tokenRsp.data.access_token; 
                    if (Buildins.function().hasValue(token.param)) {
                        head.mesToken = token.param; 
                        head.expireTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 110L, "minute"); 
                        messageTokenEntityService.update(head, Arrays.asList("id", "mesToken", "expireTime", "updatedTime"));
                        result.token = token.param; 
                    } else {
                    } 

                } else {
                } 

            } 

        } else {
{
                String _it1 = voWrapper.param.type;
                if (Buildins.function().equals(_it1, "middleNum")) {
                    tokenRsp = getAccessTokenMiddleCustomizeService.getAccessTokenMiddle(); 
                } else if (Buildins.function().equals(_it1, "newCall")) {
                    tokenRsp = getAccessTokenCustomizeService.getAccessToken(); 
                } else {
                } 

            } 
            if ((Buildins.function().equals(tokenRsp.code, "0"))) {
                token.param = tokenRsp.data.access_token; 
                if (Buildins.function().hasValue(token.param)) {
                    messageTokenEntityService.create(Buildins.function().newWithInitiation(new MessageTokenEntity(), _bean1 -> {
    _bean1.expireTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 110L, "minute"); 
    _bean1.mesToken = token.param; 
    _bean1.type = voWrapper.param.type; 
} ));
                    result.token = token.param; 
                } else {
                } 

            } else {
            } 

        } 

        return result;
    } 

}
