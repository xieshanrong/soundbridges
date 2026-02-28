package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QrCodeShareEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.DisconnectEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ExpiredEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.ShareEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.InterfaceDataStructure; 
import com.defaulttenant.soundbridges.javalogic.QrCodeSignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.GetQrCodeUrlCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QrCodeShareEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetQrCodeUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetQrCodeUrlCustomizeServiceMapper getQrCodeUrlCustomizeServiceMapper;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private QrCodeSignService qrCodeSignService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private QrCodeShareEntityService qrCodeShareEntityService;

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    public InterfaceDataStructure getQrCodeUrl(String uuid, String sessionId, String queryId) {
        LambdaParamWrapper<String> uuidWrapper = new LambdaParamWrapper<>(uuid);
        LambdaParamWrapper<String> sessionIdWrapper = new LambdaParamWrapper<>(sessionId);
        String timeStr = "";
        String codeSign = "";
        QrCodeShareEntity qrCodeShare = new QrCodeShareEntity();
        LambdaParamWrapper<String> codeUrl = new LambdaParamWrapper<>("");
        ActionRecordParamStructure paramBody = new ActionRecordParamStructure();
        QrCodeShareEntity variable1 = new QrCodeShareEntity();
        InterfaceDataStructure result = new InterfaceDataStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getQrCodeUrl入参uuid：")).append(Buildins.function().toString(uuidWrapper.param)).append(Buildins.function().toString("，sessionId：")).append(Buildins.function().toString(sessionIdWrapper.param)).append(Buildins.function().toString("，querId：")).append(Buildins.function().toString(queryId)).toString()));
        if (Buildins.function().hasValue(sessionIdWrapper.param, uuidWrapper.param, queryId)) {
            qrCodeShare = getQrCodeUrlCustomizeServiceMapper.getSql1(uuidWrapper.param); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("数据是：")).append(Buildins.function().toString(qrCodeShare)).toString()));
            timeStr = timestampService.timestamp(); 
            codeSign = qrCodeSignService.qrCodeSign(uuidWrapper.param, timeStr, naslConfigurationComponent.getCustomConfig("qrCodeAppId")); 
            codeUrl.param = new StringBuilder().append(Buildins.function().toString(naslConfigurationComponent.getCustomConfig("qrCodeBaseUrl"))).append(Buildins.function().toString("?uuid=")).append(Buildins.function().toString(uuidWrapper.param)).append(Buildins.function().toString("&timeStr=")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString("&sign=")).append(Buildins.function().toString(codeSign)).append(Buildins.function().toString("&sessionId=")).append(Buildins.function().toString(sessionIdWrapper.param)).append(Buildins.function().toString("&queryId=")).append(Buildins.function().toString(queryId)).toString(); 
            if (((Buildins.function().notEquals(qrCodeShare, null)) && Buildins.function().hasValue(qrCodeShare.id))) {
                if ((Buildins.function().equals(qrCodeShare.isEexpired, ExpiredEnumEnum.FIELD_1))) {
                    if ((Buildins.function().equals(qrCodeShare.isDisconnect, DisconnectEnumEnum.FIELD_0))) {
                        qrCodeShare.sessionId = sessionIdWrapper.param; 
                        qrCodeShare.isShare = ShareEnumEnum.FIELD_0; 
                        qrCodeShare.shareUrl = codeUrl.param; 
                        qrCodeShare.isDisconnect = DisconnectEnumEnum.FIELD_1; 
                        qrCodeShare.isEexpired = ExpiredEnumEnum.FIELD_1; 
                        qrCodeShare.uuid = uuidWrapper.param; 

                        qrCodeShareEntityService.update(qrCodeShare, Arrays.asList("id", "shareUrl", "isEexpired", "sessionId", "isShare", "isDisconnect", "uuid", "updatedTime"));
                        result.code = "0"; 
                        result.message = "创建二维码链接成功"; 
                        result.url = codeUrl.param; 

                    } else {
                        if ((Buildins.function().equals(qrCodeShare.isShare, ShareEnumEnum.FIELD_0))) {
                            qrCodeShare.shareUrl = codeUrl.param; 
                            qrCodeShare.isEexpired = ExpiredEnumEnum.FIELD_1; 
                            qrCodeShare.sessionId = sessionIdWrapper.param; 

                            qrCodeShareEntityService.update(qrCodeShare, Arrays.asList("id", "shareUrl", "isEexpired", "sessionId", "updatedTime"));
                            result.code = "0"; 
                            result.message = "创建二维码链接成功"; 
                            result.url = codeUrl.param; 

                        } else {
                            result.code = "1"; 
                            result.message = "已分享"; 

                        } 

                    } 

                } else {
                    if ((Buildins.function().equals(qrCodeShare.isDisconnect, DisconnectEnumEnum.FIELD_0))) {
                        qrCodeShare.isShare = ShareEnumEnum.FIELD_0; 
                        qrCodeShare.shareUrl = codeUrl.param; 
                        qrCodeShare.isEexpired = ExpiredEnumEnum.FIELD_1; 
                        qrCodeShare.sessionId = sessionIdWrapper.param; 
                        qrCodeShare.isDisconnect = DisconnectEnumEnum.FIELD_1; 

                        variable1 = qrCodeShareEntityService.update(qrCodeShare, null); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("入参444：")).append(Buildins.function().toString(qrCodeShare)).append(Buildins.function().toString("，更新之后444：")).append(Buildins.function().toString(variable1)).toString()));
                        result.code = "0"; 
                        result.message = "创建二维码链接成功"; 
                        result.url = codeUrl.param; 

                    } else {
                        if ((Buildins.function().equals(qrCodeShare.isShare, ShareEnumEnum.FIELD_0))) {
                            qrCodeShare.isShare = ShareEnumEnum.FIELD_0; 
                            qrCodeShare.shareUrl = codeUrl.param; 
                            qrCodeShare.isEexpired = ExpiredEnumEnum.FIELD_1; 
                            qrCodeShare.sessionId = sessionIdWrapper.param; 
                            qrCodeShare.isDisconnect = DisconnectEnumEnum.FIELD_1; 

                            qrCodeShareEntityService.update(qrCodeShare, Arrays.asList("id", "shareUrl", "isEexpired", "sessionId", "updatedTime", "isDisconnect"));
                            result.code = "0"; 
                            result.message = "创建二维码链接成功"; 
                            result.url = codeUrl.param; 

                        } else {
                            result.code = "1"; 
                            result.message = "分享人未断开无法生成新二维码"; 

                        } 

                    } 

                } 

            } else {
                qrCodeShareEntityService.create(Buildins.function().newWithInitiation(new QrCodeShareEntity(), _bean1 -> {
    _bean1.sessionId = sessionIdWrapper.param; 
    _bean1.isShare = ShareEnumEnum.FIELD_0; 
    _bean1.shareUrl = codeUrl.param; 
    _bean1.isDisconnect = DisconnectEnumEnum.FIELD_1; 
    _bean1.isEexpired = ExpiredEnumEnum.FIELD_1; 
    _bean1.uuid = uuidWrapper.param; 
} ));
                result.code = "0"; 
                result.message = "创建二维码链接成功"; 
                result.url = codeUrl.param; 

            } 

        } else {
            result.code = "1"; 
            result.message = "参数不能为空"; 

        } 

        paramBody.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        paramBody.type = ActionRecordTypeEnumEnum.FIELD_15; 
        paramBody.logContent = new StringBuilder().append(Buildins.function().toString("调用getQrCodeUrl入参uuid：")).append(Buildins.function().toString(uuidWrapper.param)).append(Buildins.function().toString("，sessionId：")).append(Buildins.function().toString(sessionIdWrapper.param)).append(Buildins.function().toString("，querId：")).append(Buildins.function().toString(queryId)).append(Buildins.function().toString(", result:")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString(); 

        createActionRecordCustomizeService.createActionRecord(paramBody);
        if (((Buildins.function().notEquals(result, null)) && (Buildins.function().notEquals(result.url, null)))) {
            result.url = (result.url + "&debug=1"); 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getQrCodeUrl回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
