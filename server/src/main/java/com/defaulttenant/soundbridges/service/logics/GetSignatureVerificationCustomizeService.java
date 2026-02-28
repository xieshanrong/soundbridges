package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.InterfaceDataStructure; 
import com.defaulttenant.soundbridges.javalogic.QrCodeSignService; 
import com.defaulttenant.soundbridges.javalogic.TimestampValidService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSignatureVerificationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private TimestampValidService timestampValidService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private QrCodeSignService qrCodeSignService;

    public InterfaceDataStructure getSignatureVerification(String signStr, String timeStr, String uuid) {
        String sign = "";
        Boolean timeValid = false;
        InterfaceDataStructure result = new InterfaceDataStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getSignatureVerification入参signStr：")).append(Buildins.function().toString(signStr)).append(Buildins.function().toString("，timeStr：")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString("，uuid：")).append(Buildins.function().toString(uuid)).toString()));
        timeValid = timestampValidService.timestampValid(timeStr, naslConfigurationComponent.getCustomConfig("qrCodeDuration")); 
        if (timeValid) {
            sign = qrCodeSignService.qrCodeSign(uuid, timeStr, naslConfigurationComponent.getCustomConfig("qrCodeAppId")); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("签名对比：sign：")).append(Buildins.function().toString(sign)).append(Buildins.function().toString("，signStr:")).append(Buildins.function().toString(signStr)).toString()));
            if ((Buildins.function().equals(signStr, sign))) {
                result.code = "0"; 
                result.message = "签名校验成功"; 

            } else {
                result.code = "1"; 
                result.message = "分享错误，请重新扫码分享!"; 

            } 

        } else {
            result.message = "分享码过期，请重新扫码分享!"; 
            result.code = "1"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getSignatureVerification回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
