package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.CallControlQueryReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallControlQueryRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.NewCallControlQueryCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CallRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class NewCallControlQueryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private NewCallControlQueryCustomizeServiceMapper newCallControlQueryCustomizeServiceMapper;

    @Autowired
    private PhysicalCardCustomizeService physicalCardCustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private CallRecordsEntityService callRecordsEntityService;

    public CallControlQueryRspStructure newCallControlQuery(CallControlQueryReqStructure vo) {
        List<CallRecordsEntity> list = new ArrayList<>();
        CallRecordsEntity head = new CallRecordsEntity();
        Long direction = 0L;
        String calledPh = "";
        String model = "";
        String streamUrl = "";
        List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> modelList = new ArrayList<>();
        String phAes = "";
        AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8 headModel = new AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8();
        String engineId = "";
        CallControlQueryRspStructure result = new CallControlQueryRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("中间号XB模式呼叫控制查询入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).toString()));
        vo.callerNo = aesEncService.aesEnc(vo.callerNo); 
        vo.calledNo = aesEncService.aesEnc(vo.calledNo); 
        vo.physicalCardNo = aesEncService.aesEnc(vo.physicalCardNo); 
        if (vo.isPhysicalCard) {
            streamUrl = naslConfigurationComponent.getCustomConfig("middleNumStreamUrl"); 
            model = naslConfigurationComponent.getCustomConfig("middleNumModel"); 
            phAes = vo.physicalCardNo; 
            modelList = newCallControlQueryCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(phAes); 
            if ((Buildins.function().length(modelList).compareTo(0L) > 0)) {
                headModel = Buildins.function().listHead(modelList); 
                if (Buildins.function().hasValue(headModel.userModelSet.modelId)) {
                    model = headModel.userModelSet.modelId; 
                } else {
                } 

            } else {
            } 

            result.code = "0000"; 
            result.message = "成功"; 
            result.streamUrl = streamUrl; 
            result.model = model; 

            physicalCardCustomizeService.physicalCard(vo.callerNo, vo.calledNo, vo.callId, vo.physicalCardNo);
        } else {
            list = Buildins.function().listTransform(newCallControlQueryCustomizeServiceMapper.getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(vo), (item) -> item.callRecords); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                streamUrl = naslConfigurationComponent.getCustomConfig("middleNumStreamUrl"); 
                head = Buildins.function().listHead(list); 
                direction = 1L; 
                calledPh = head.numB; 
                engineId = "paraformer"; 
                model = naslConfigurationComponent.getCustomConfig("middleNumModel"); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询个人模型为：")).append(Buildins.function().toString(calledPh)).toString()));
                modelList = newCallControlQueryCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C81(vo); 
                if ((Buildins.function().length(modelList).compareTo(0L) > 0)) {
                    headModel = Buildins.function().listHead(modelList); 
                    if (Buildins.function().hasValue(headModel.userModelSet.modelId)) {
                        model = headModel.userModelSet.modelId; 
                    } else {
                    } 

                } else {
                } 

                calledPh = aesDecService.aesDec(calledPh); 
                result.code = "0000"; 
                result.message = "成功"; 
                result.streamUrl = streamUrl; 
                result.direction = direction; 
                result.realCalledNo = calledPh; 
                result.model = model; 
                result.displayNo = aesDecService.aesDec(vo.calledNo); 

                head.callId = vo.callId; 
                head.modelId = model; 
                head.numA = vo.callerNo; 

                callRecordsEntityService.update(head, Arrays.asList("id", "callId", "updatedTime", "modelId", "numA"));
            } else {
                result.code = "1001"; 
                result.message = "无呼叫控制信息"; 

            } 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("中间号XB模式呼叫控制查询返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
