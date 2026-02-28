package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.CallControlQueryReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallControlQueryRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.CallControlQueryCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CallRecordsEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import java.util.Objects; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CallControlQueryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NewCallControlQueryCustomizeService newCallControlQueryCustomizeService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CallControlQueryCustomizeServiceMapper callControlQueryCustomizeServiceMapper;

    @Autowired
    private PhysicalCardCustomizeService physicalCardCustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private CallRecordsEntityService callRecordsEntityService;

    public CallControlQueryRspStructure callControlQuery(CallControlQueryReqStructure vo) {
        List<CallRecordsEntity> list = new ArrayList<>();
        CallRecordsEntity head = new CallRecordsEntity();
        String listenPh = "";
        Long direction = 0L;
        String calledPh = "";
        String model = "";
        String streamUrl = "";
        List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> modelList = new ArrayList<>();
        String phAes = "";
        AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8 headModel = new AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8();
        String engineId = "";
        CallControlQueryRspStructure result = new CallControlQueryRspStructure();
        if (true) {
            result = newCallControlQueryCustomizeService.newCallControlQuery(vo); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("中间号呼叫控制查询入参：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).toString()));
            vo.callerNo = aesEncService.aesEnc(vo.callerNo); 
            vo.calledNo = aesEncService.aesEnc(vo.calledNo); 
            vo.physicalCardNo = aesEncService.aesEnc(vo.physicalCardNo); 
            if (vo.isPhysicalCard) {
                streamUrl = naslConfigurationComponent.getCustomConfig("middleNumStreamUrl"); 
                model = naslConfigurationComponent.getCustomConfig("middleNumModel"); 
                phAes = vo.physicalCardNo; 
                modelList = callControlQueryCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(phAes); 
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
                list = Buildins.function().listTransform(callControlQueryCustomizeServiceMapper.getAnonymousStructure_B32EFF3AF2483CD6691DF5B6B7BC3735(vo), (item) -> item.callRecords); 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    streamUrl = naslConfigurationComponent.getCustomConfig("middleNumStreamUrl"); 
                    head = Buildins.function().listHead(list); 
{
                        Long _it0 = head.listener;
                        if (Buildins.function().equals((Objects.isNull(_it0) ? null : new BigDecimal(String.valueOf(_it0))), (Objects.isNull(0L) ? null : new BigDecimal(String.valueOf(0L))))) {
                            listenPh = head.numA; 
                            if ((Buildins.function().equals(vo.callerNo, head.numA))) {
                                direction = 1L; 
                                calledPh = head.numB; 
                            } else {
                                direction = 2L; 
                                calledPh = head.numA; 
                            } 

                        } else if (Buildins.function().equals((Objects.isNull(_it0) ? null : new BigDecimal(String.valueOf(_it0))), (Objects.isNull(1L) ? null : new BigDecimal(String.valueOf(1L))))) {
                            listenPh = head.numB; 
                            if ((Buildins.function().equals(vo.callerNo, head.numB))) {
                                direction = 1L; 
                                calledPh = head.numA; 
                            } else {
                                direction = 2L; 
                                calledPh = head.numB; 
                            } 

                        } else {
                        } 

                    } 
                    engineId = "paraformer"; 
                    model = naslConfigurationComponent.getCustomConfig("middleNumModel"); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询个人模型为：")).append(Buildins.function().toString(calledPh)).toString()));
                    modelList = callControlQueryCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C81(listenPh); 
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
                    callRecordsEntityService.update(head, Arrays.asList("id", "callId"));
                } else {
                    result.code = "1001"; 
                    result.message = "无呼叫控制信息"; 

                } 

            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("中间号呼叫控制查询返回：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } 

        return result;
    } 

}
