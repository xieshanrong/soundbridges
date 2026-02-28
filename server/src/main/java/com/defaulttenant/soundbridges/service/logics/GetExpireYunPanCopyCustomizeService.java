package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.GetExpireYunPanCopyCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetExpireYunPanCopyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetExpireYunPanCopyCustomizeServiceMapper getExpireYunPanCopyCustomizeServiceMapper;

    public String getExpireYunPanCopy(String ph) {
        List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> variable1 = new ArrayList<>();
        AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A res = new AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A();
        String userId = "";
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> userList = new ArrayList<>();
        AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C head = new AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C();
        String result = "";
        if (Buildins.function().hasValue(ph)) {
            userList = getExpireYunPanCopyCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(ph); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(userList); 
                userId = head.lCAPUser.userId; 
            } else {
            } 

            variable1 = getExpireYunPanCopyCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId); 
            if ((Buildins.function().length(variable1).compareTo(1L) >= 0)) {
                res = Buildins.function().listHead(variable1); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("res")).append(Buildins.function().toString(res)).toString()));
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("输出判断条件")).append(Buildins.function().toString((Buildins.function().hasValue(res.cloudDiskRecord.expireTime) && (res.cloudDiskRecord.expireTime.compareTo(Buildins.function().currDateTime("global")) > 0)))).toString()));
                if ((Buildins.function().hasValue(res.cloudDiskRecord.expireTime) && (res.cloudDiskRecord.expireTime.compareTo(Buildins.function().currDateTime("global")) > 0))) {
                    result = "1"; 
                } else {
                    result = "0"; 
                } 

            } else {
                result = "0"; 
            } 

        } else {
        } 

        return result;
    } 

}
