package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.CallRelReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallRelRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.QueryCallRelatedCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.List; 
import java.util.Objects; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryCallRelatedCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private QueryCallRelatedCustomizeServiceMapper queryCallRelatedCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    public CallRelRspStructure queryCallRelated(CallRelReqStructure vo) {
        List<AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735> list = new ArrayList<>();
        AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735 head = new AnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735();
        CallRelRspStructure result = new CallRelRspStructure();
        if ((Buildins.function().hasValue(vo.ph) || Buildins.function().hasValue(vo.callId))) {
            if (Buildins.function().hasValue(vo.ph)) {
                vo.ph = aesEncService.aesEnc(vo.ph); 
            } else {
            } 

            list = queryCallRelatedCustomizeServiceMapper.getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(vo); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
{
                    Long _it0 = head.callRecords.listener;
                    if (Buildins.function().equals((Objects.isNull(_it0) ? null : new BigDecimal(String.valueOf(_it0))), (Objects.isNull(0L) ? null : new BigDecimal(String.valueOf(0L))))) {
                        result.listeningPh = aesDecService.aesDec(head.callRecords.numA); 

                    } else if (Buildins.function().equals((Objects.isNull(_it0) ? null : new BigDecimal(String.valueOf(_it0))), (Objects.isNull(1L) ? null : new BigDecimal(String.valueOf(1L))))) {
                        result.listeningPh = aesDecService.aesDec(head.callRecords.numB); 

                    } else {
                    } 

                } 
                result.callId = head.callRecords.callId; 
                result.numA = aesDecService.aesDec(head.callRecords.numA); 
                result.numB = aesDecService.aesDec(head.callRecords.numB); 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
