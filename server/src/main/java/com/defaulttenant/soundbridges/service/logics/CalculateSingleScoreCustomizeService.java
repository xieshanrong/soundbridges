package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import javax.annotation.Resource; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA.CalculateSingleScoreBodyStructure; 
import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA.ApiReturnOfCalculateSingleScoreStructure; 
import org.springframework.http.HttpMethod; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import java.math.BigDecimal; 

@Service
public class CalculateSingleScoreCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    public String calculateSingleScore(String label, String text) {
        CalculateSingleScoreBodyStructure body = new CalculateSingleScoreBodyStructure();
        ApiReturnOfCalculateSingleScoreStructure rsp = new ApiReturnOfCalculateSingleScoreStructure();
        String totalScore = "";
        BigDecimal score = BigDecimal.ZERO;
        String result = "";
        body.response1 = text; 
        body.label = label; 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("计算分数入参：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfCalculateSingleScoreStructure>().setUrl(appAddr.getAddr().getOrDefault("HI_TrasPA", "") + "/calculate_single_score").setOpenSsl(appAddr.getAddr().get("HI_TrasPA-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfCalculateSingleScoreStructure.class)).getResult(); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("计算分数结果：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(rsp))).toString()));
        if ((CommonFunctionUtil.equals(rsp.code, "200"))) {
            score = (rsp.data.total_score.multiply(BigDecimal.valueOf(100L))); 
            totalScore = CommonFunctionUtil.formatNumber(score, 1L, false, false, "prefix", ""); 
            result = totalScore; 
        } else {
        } 

        return result;
    } 

}
