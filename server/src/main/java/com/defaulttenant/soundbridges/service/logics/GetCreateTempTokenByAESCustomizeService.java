package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.ResultTempTokenStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.GetCreateTempTokenByAESCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import com.example.lcbIpUtil.model.VO.IpModel; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getCreateTempTokenByAES入参：")).append(Buildins.function().toString(tempToken)).toString()));
        StrAES = (tempToken.userId + tempToken.userName); 
        StrByAesEnc = aesEncService.aesEnc(StrAES); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("传入加密数据：")).append(Buildins.function().toString(strParam)).append(Buildins.function().toString("，加密数据：")).append(Buildins.function().toString(StrByAesEnc)).toString()));
        if ((Buildins.function().equals(StrByAesEnc, strParam))) {
            ipResult = loginInfoUtil.ipModel(); 
            tempToken.loginStaus = "1"; 
            tempToken.loginBrowser = ipResult.browserName; 
            tempToken.loginOperatingSystem = ipResult.osName; 

            tempTokenList = getCreateTempTokenByAESCustomizeServiceMapper.getSql1(tempToken); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新增用户：")).append(Buildins.function().toString(tempTokenList)).toString()));
            if (((Buildins.function().notEquals(null, tempTokenList)) && (Buildins.function().length(tempTokenList).compareTo(0L) > 0))) {
                for (Long index = 0L; index < tempTokenList.size(); index++) {
                    SoundBridgesTempTokenEntity item = tempTokenList.get(index.intValue());
                    if ((Buildins.function().notEquals(item.userId, "254325bea39a0f0d28312adc7eb63a53"))) {
                        updateTempToken = Buildins.function().clone(item); 
                        soundBridgesTempTokenEntityService.update(updateTempToken, null);
                    } else {
                    } 

                } 

            } else {
            } 

            result.code = 0L; 
            result.tempToken = soundBridgesTempTokenEntityService.create(tempToken); 
            result.msg = "操作成功！"; 

        } else {
            result.code = 1L; 
            result.msg = "非法操作！"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getCreateTempTokenByAES回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
