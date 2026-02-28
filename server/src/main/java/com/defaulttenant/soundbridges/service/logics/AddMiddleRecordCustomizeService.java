package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.MiddleNumRecordVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.AddMiddleRecordCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MiddleCallRecordsEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AddMiddleRecordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private AddMiddleRecordCustomizeServiceMapper addMiddleRecordCustomizeServiceMapper;

    @Autowired
    private MiddleCallRecordsEntityService middleCallRecordsEntityService;

    @Autowired
    private GetMiddleRecordByCallIdCustomizeService getMiddleRecordByCallIdCustomizeService;

    public void addMiddleRecord(MiddleNumRecordVoStructure vo) {
        LambdaParamWrapper<MiddleNumRecordVoStructure> voWrapper = new LambdaParamWrapper<>(vo);
        List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> modelList = new ArrayList<>();
        AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8 head = new AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8();
        LambdaParamWrapper<String> modelId = new LambdaParamWrapper<>("");
        MiddleCallRecordsEntity record = new MiddleCallRecordsEntity();
        if (Buildins.function().hasValue(voWrapper.param.event)) {
{
                String _it0 = voWrapper.param.event;
                if (Buildins.function().equals(_it0, "ringing")) {
                    voWrapper.param.middleNum = aesEncService.aesEnc(voWrapper.param.middleNum); 
                    voWrapper.param.calledNo = aesEncService.aesEnc(voWrapper.param.calledNo); 
                    voWrapper.param.callerNo = aesEncService.aesEnc(voWrapper.param.callerNo); 

                    modelList = addMiddleRecordCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(voWrapper.param); 
                    if ((Buildins.function().length(modelList).compareTo(0L) > 0)) {
                        head = Buildins.function().listHead(modelList); 
                        if (Buildins.function().hasValue(head.userModelSet.modelId)) {
                            modelId.param = head.userModelSet.modelId; 
                        } else {
                        } 

                    } else {
                    } 

                    middleCallRecordsEntityService.create(Buildins.function().newWithInitiation(new MiddleCallRecordsEntity(), _bean1 -> {
    _bean1.numA = voWrapper.param.callerNo; 
    _bean1.numB = voWrapper.param.calledNo; 
    _bean1.numX = voWrapper.param.middleNum; 
    _bean1.callId = voWrapper.param.callId; 
    _bean1.ringingTime = voWrapper.param.callTime; 
    _bean1.callEvent = voWrapper.param.event; 
    _bean1.modelId = modelId.param; 
} ));
                } else if (Buildins.function().equals(_it0, "pickUp")) {
                } else if (Buildins.function().equals(_it0, "hangUp")) {
                    record = getMiddleRecordByCallIdCustomizeService.getMiddleRecordByCallId(voWrapper.param.callId); 
                    if (Buildins.function().hasValue(record)) {
                        record.hangUpTime = voWrapper.param.callTime; 
                        record.callEvent = voWrapper.param.event; 

                        middleCallRecordsEntityService.update(record, Arrays.asList("id", "updatedTime", "hangUpTime", "callEvent"));
                    } else {
                    } 

                } else {
                } 

            } 
        } else {
        } 

        return ;
    } 

}
