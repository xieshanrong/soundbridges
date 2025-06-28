package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import java.util.ArrayList; 
import com.example.lcbIpUtil.model.VO.IpModel; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.ResultTempTokenStructure; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.GetCreateTempTokenByAESCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetCreateTempTokenByAESCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoginInfoUtil loginInfoUtil;

    @Autowired
    private GetCreateTempTokenByAESCustomizeServiceMapper getCreateTempTokenByAESCustomizeServiceMapper;

    @Autowired
    private SoundBridgesTempTokenEntityService soundBridgesTempTokenEntityService;

    public ResultTempTokenStructure getCreateTempTokenByAES(SoundBridgesTempTokenEntity tempToken, String strParam) {
        String StrAES = "";
        String StrByAesEnc = "";
        IpModel ipResult = new IpModel();
        List<SoundBridgesTempTokenEntity> tempTokenList = new ArrayList<>();
        SoundBridgesTempTokenEntity updateTempToken = new SoundBridgesTempTokenEntity();
        ResultTempTokenStructure result = new ResultTempTokenStructure();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getCreateTempTokenByAES入参：")).append(CommonFunctionUtil.toString(tempToken)).toString()));
        StrAES = (tempToken.userId + tempToken.userName); 
        StrByAesEnc = aesEncService.aesEnc(StrAES); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("传入加密数据：")).append(CommonFunctionUtil.toString(strParam)).append(CommonFunctionUtil.toString("，加密数据：")).append(CommonFunctionUtil.toString(StrByAesEnc)).toString()));
        if ((CommonFunctionUtil.equals(StrByAesEnc, strParam))) {
            ipResult = loginInfoUtil.ipModel(); 
            tempToken.loginAddress = (ipResult.subdivision + ("." + ipResult.city)); 
            tempToken.loginBrowser = ipResult.browserName; 
            tempToken.loginIp = ipResult.ip; 
            tempToken.loginOperatingSystem = ipResult.osName; 
            tempToken.loginStaus = "1"; 

            tempTokenList = getCreateTempTokenByAESCustomizeServiceMapper.getSql1(tempToken); 
            if (((CommonFunctionUtil.notEquals(tempTokenList, null)) && (CommonFunctionUtil.length(tempTokenList).compareTo(0L) > 0))) {
                updateTempToken = CommonFunctionUtil.get(tempTokenList, 0L); 
                updateTempToken.loginStaus = "1"; 
                soundBridgesTempTokenEntityService.update(updateTempToken, null);
            } else {
            } 

            result.code = 0L; 
            result.tempToken = soundBridgesTempTokenEntityService.create(tempToken); 
            result.msg = "操作成功！"; 

        } else {
            result.code = 1L; 
            result.msg = "非法操作！"; 

        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getCreateTempTokenByAES回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
