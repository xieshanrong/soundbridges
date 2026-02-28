package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA.ApiReturnOfCalculateSingleScoreStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.HI_TrasPA.CalculateSingleScoreBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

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
        if (Buildins.function().hasValue(text)) {
            body.response1 = text; 
            body.label = label; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("计算分数入参：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
            rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfCalculateSingleScoreStructure>().setUrl(appAddr.getAddr().getOrDefault("HI_TrasPA", "") + "/calculate_single_score").setOpenSsl(appAddr.getAddr().get("HI_TrasPA-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfCalculateSingleScoreStructure.class)).getResult(); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("计算分数结果：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
            if ((Buildins.function().equals(rsp.code, "200"))) {
                score = (rsp.data.total_score.multiply(BigDecimal.valueOf(100L))); 
                totalScore = Buildins.function().formatNumber(score, 1L, false, false, "prefix", ""); 
                if ((Buildins.function().equals(totalScore, "100.0"))) {
                    totalScore = "100"; 
                } else {
                } 

                result = totalScore; 
            } else {
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString("没有待评估分数，打0分"));
            result = "0"; 
        } 

        return result;
    } 

}
