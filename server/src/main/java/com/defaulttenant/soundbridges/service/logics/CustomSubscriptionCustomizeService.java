package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NewCallSubscriptionsEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.StatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.CustomSubRspDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.CustomSubRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.CustomSubStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AtomicCapabilities.ApiReturnOfNewCallsubscriptionStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecryptService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.javalogic.PlusMinutesService; 
import com.defaulttenant.soundbridges.repository.CustomSubscriptionCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.NewCallSubscriptionsEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CustomSubscriptionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private Md5HexService md5HexService;

    @Autowired
    private AesDecryptService aesDecryptService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private CustomSubscriptionCustomizeServiceMapper customSubscriptionCustomizeServiceMapper;

    @Autowired
    private NewCallSubscriptionCustomizeService newCallSubscriptionCustomizeService;

    @Autowired
    private PlusMinutesService plusMinutesService;

    @Autowired
    private NewCallSubscriptionsEntityService newCallSubscriptionsEntityService;

    public CustomSubRspStructure customSubscription(CustomSubStructure vo, String traceId, String timestamp) {
        String decrypt = "";
        ApiReturnOfNewCallsubscriptionStructure rsp = new ApiReturnOfNewCallsubscriptionStructure();
        String aesStr = "";
        List<NewCallSubscriptionsEntity> list = new ArrayList<>();
        NewCallSubscriptionsEntity head = new NewCallSubscriptionsEntity();
        String nowtime = "";
        String plusTime = "";
        CustomSubRspStructure rspdata = new CustomSubRspStructure();
        CustomSubRspDataStructure data = new CustomSubRspDataStructure();
        String originalDataStr = "";
        String joinstr = "";
        String mdSign = "";
        CustomSubRspStructure result = new CustomSubRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("定制订阅新通话入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).append(Buildins.function().toString("，请求头：")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString("，")).append(Buildins.function().toString(timestamp)).toString()));
        rspdata = Buildins.function().newWithInitiation(new CustomSubRspStructure(), _bean1 -> {}); 
        data = Buildins.function().newWithInitiation(new CustomSubRspDataStructure(), _bean1 -> {}); 
        originalDataStr = JacksonUtils.toJson(vo.originalData); 
        joinstr = new StringBuilder().append(Buildins.function().toString("PLATFORM1031")).append(Buildins.function().toString(traceId)).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString(originalDataStr)).toString(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("签名校验前：")).append(Buildins.function().toString(joinstr)).toString()));
        mdSign = md5HexService.md5Hex(joinstr); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("签名校验后：")).append(Buildins.function().toString(mdSign)).toString()));
        if ((Buildins.function().equals(vo.sign, mdSign))) {
            decrypt = aesDecryptService.aesDecrypt(vo.originalData.callingNumber); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("定制订阅新通话解密后：")).append(Buildins.function().toString(decrypt)).toString()));
            rspdata.resultCode = "00000"; 
            if (Buildins.function().hasValue(decrypt)) {
                aesStr = aesEncService.aesEnc(decrypt); 
                list = Buildins.function().listTransform(customSubscriptionCustomizeServiceMapper.getAnonymousStructure_7255863007C8A9A37CF12371385685B6(aesStr), (item) -> item.newCallSubscriptions); 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    head = Buildins.function().listHead(list); 
                    if ((Buildins.function().equals(head.openStatusStr, StatusEnumEnum.FIELD_0))) {
                        rsp = newCallSubscriptionCustomizeService.newCallSubscription(aesStr); 
                        if ((Buildins.function().equals(rsp.resultCode, "00000"))) {
                            nowtime = Buildins.function().toString(Buildins.function().currDateTime("global"), "global"); 
                            plusTime = plusMinutesService.plusMinutes(nowtime, vo.originalData.expirationDate); 
                            head.phoneStr = aesStr; 
                            head.expirationDate = plusTime; 
                            head.openStatusStr = StatusEnumEnum.FIELD_1; 

                            newCallSubscriptionsEntityService.createOrUpdate(head, null);
                            data.expirationDate = plusTime; 
                            data.msg = "成功"; 
                            data.code = "0000000"; 

                            rspdata.rspData = data; 
                        } else {
                            rspdata.resultCode = "BAB500"; 
                        } 

                    } else {
                        nowtime = Buildins.function().toString(Buildins.function().currDateTime("global"), "global"); 
                        plusTime = plusMinutesService.plusMinutes(nowtime, vo.originalData.expirationDate); 
                        head.phoneStr = aesStr; 
                        head.expirationDate = plusTime; 

                        newCallSubscriptionsEntityService.createOrUpdate(head, null);
                        data.expirationDate = plusTime; 
                        data.msg = "成功"; 
                        data.code = "0000000"; 

                        rspdata.rspData = data; 
                    } 

                } else {
                    rsp = newCallSubscriptionCustomizeService.newCallSubscription(aesStr); 
                    if ((Buildins.function().equals(rsp.resultCode, "00000"))) {
                        nowtime = Buildins.function().toString(Buildins.function().currDateTime("global"), "global"); 
                        plusTime = plusMinutesService.plusMinutes(nowtime, vo.originalData.expirationDate); 
                        head.phoneStr = aesStr; 
                        head.expirationDate = plusTime; 
                        head.direction = 1L; 
                        head.openStatusStr = StatusEnumEnum.FIELD_1; 

                        newCallSubscriptionsEntityService.createOrUpdate(head, null);
                        data.expirationDate = plusTime; 
                        data.msg = "成功"; 
                        data.code = "0000000"; 

                        rspdata.rspData = data; 
                    } else {
                        rspdata.resultCode = "BAB500"; 
                    } 

                } 

            } else {
                rspdata.resultCode = "BAB500"; 
            } 

        } else {
            rspdata.resultCode = "A900007"; 
        } 

        result = rspdata; 
        return result;
    } 

}
