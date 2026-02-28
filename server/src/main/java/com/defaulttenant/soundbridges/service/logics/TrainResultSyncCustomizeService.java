package com.defaulttenant.soundbridges.service.logics; 

import com.cola.backendTracking.api.LogApi; 
import com.cola.backendTracking.model.LogParam; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.BackendLogParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.TrainResultSyncReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.TrainResultSyncRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C; 
import com.defaulttenant.soundbridges.javalogic.AesDecryptByEcbService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.JudgeStartService; 
import com.defaulttenant.soundbridges.javalogic.TimestampService; 
import com.defaulttenant.soundbridges.repository.TrainResultSyncCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.defaulttenant.soundbridges.web.interceptor.annotation.HttpResponseAround; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.math.RoundingMode; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class TrainResultSyncCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecryptByEcbService aesDecryptByEcbService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private TrainResultSyncCustomizeServiceMapper trainResultSyncCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private AddGeneralModelCustomizeService addGeneralModelCustomizeService;

    @Autowired
    private GetUserIdByPhCustomizeService getUserIdByPhCustomizeService;

    @Autowired
    private UpdateUserModelSetCustomizeService updateUserModelSetCustomizeService;

    @Autowired
    private JudgeStartService judgeStartService;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private UpdateCollectionProgressCustomizeService updateCollectionProgressCustomizeService;

    @Autowired
    private SendBlankMesCustomizeService sendBlankMesCustomizeService;

    @Autowired
    private TimestampService timestampService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private LogApi logApi;

    @Autowired
    private DelModelAndUpdateCollectionProcessCustomizeService delModelAndUpdateCollectionProcessCustomizeService;

    @Autowired
    private AutomaticTrainingCustomizeService automaticTrainingCustomizeService;

    @HttpResponseAround
    public TrainResultSyncRspStructure trainResultSync(TrainResultSyncReqStructure vo) {
        String decPh = "";
        String aesEnc = "";
        String userid = "";
        List<UserModelSetEntity> userModelSetList = new ArrayList<>();
        UserModelSetEntity userModel = new UserModelSetEntity();
        Long wer = 0L;
        String werStr = "";
        Long werInt = 0L;
        Boolean judge = false;
        List<AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C> list = new ArrayList<>();
        AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C head = new AnonymousStructure_3BB1894C573E7D82DC6A092B178D986C();
        String eventLink = "";
        String reqTime = "";
        BackendLogParamStructure backendLogParam = new BackendLogParamStructure();
        LogParam logParam = new LogParam();
        String generalPh = "";
        TrainResultSyncRspStructure result = new TrainResultSyncRspStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练结果同步：号码为：")).append(Buildins.function().toString(vo.body.msisdn)).append(Buildins.function().toString("，入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(vo))).toString()));
        decPh = aesDecryptByEcbService.aesDecryptByEcb(vo.body.msisdn); 
        aesEnc = aesEncService.aesEnc(decPh); 
        list = trainResultSyncCustomizeServiceMapper.getAnonymousStructure_3BB1894C573E7D82DC6A092B178D986C(aesEnc, vo); 
        if ((Buildins.function().equals(vo.body.trainResult, "1"))) {
            generalPh = aesEncService.aesEnc(naslConfigurationComponent.getCustomConfig("generalModelPh")); 
            if ((Buildins.function().equals(generalPh, aesEnc))) {
                addGeneralModelCustomizeService.addGeneralModel(vo.body.name, vo.body.modelId, vo.body.taskId, vo.body.trainFinishTime, vo.body.wer);
                result.resultCode = "0"; 
                result.msg = "成功"; 

                return result;
            } else {
            } 

            userid = getUserIdByPhCustomizeService.getUserIdByPh(aesEnc); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练结果同步：号码为：")).append(Buildins.function().toString(vo.body.msisdn)).append(Buildins.function().toString("，加密后号码为：")).append(Buildins.function().toString(JacksonUtils.toJson(aesEnc))).append(Buildins.function().toString("，查询出的userid为：")).append(Buildins.function().toString(userid)).toString()));
            if (Buildins.function().hasValue(userid)) {
                userModelSetList = Buildins.function().listTransform(trainResultSyncCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(vo, userid), (item) -> item.userModelSet); 
                for (Long index = 0L; index < userModelSetList.size(); index++) {
                    UserModelSetEntity item = userModelSetList.get(index.intValue());
                    updateUserModelSetCustomizeService.updateUserModelSet(userid);
                    wer = Buildins.function().convert(vo.body.wer, Long.class); 
                    judge = judgeStartService.judgeStart(vo.body.wer); 
                    if (((Buildins.function().equals(wer, 0L)) || judge)) {
                        werStr = "0"; 
                    } else {
                        werInt = Buildins.function().round((BigDecimal.valueOf(wer).divide(BigDecimal.valueOf(100L), MathContext.DECIMAL128)), RoundingMode.HALF_UP); 
                        werStr = new StringBuilder().append(Buildins.function().toString(werInt)).append(Buildins.function().toString("%")).toString(); 
                    } 

                    item.isUse = IsUseEnumEnum.FIELD_1; 
                    item.viewed = false; 
                    item.trainingModel = "模型A"; 
                    item.modelId = vo.body.modelId; 
                    item.accuracyRate = werStr; 

                    userModel = userModelSetEntityService.update(item, Arrays.asList("id", "updatedTime", "accuracyRate", "modelId", "isUse", "viewed", "trainingModel")); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("userModel:")).append(Buildins.function().toString(userModel)).toString()));
                    updateCollectionProgressCustomizeService.updateCollectionProgress(userid, item.trainingDataVolume);
                } 

                if ((Buildins.function().length(userModelSetList).compareTo(0L) > 0)) {
                    if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                        eventLink = naslConfigurationComponent.getCustomConfig("eventLink"); 
                        sendBlankMesCustomizeService.sendBlankMes(new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), new StringBuilder().append(Buildins.function().toString("[无障碍]温馨提醒：您的专属语音模型已就绪！您已解锁“发祝福有礼”任务，录制一句新年祝福，并生成您的专属祝福语音，分享给亲朋好友即可领取奖励！点击链接马上参加 ")).append(Buildins.function().toString(eventLink)).toString());
                    } else {
                        reqTime = timestampService.timestamp(); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练结果同步接口时间戳：")).append(Buildins.function().toString(reqTime)).toString()));
                        sendBlankMesCustomizeService.sendBlankMes(new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "【中移互联】[中移无障碍]您的专属ASR模型已经训练完成，打开小程序体验吧！");
                        LCAP_LOGGER.info(Buildins.function().toString("模型训练结果同步接口：埋点开始------------------------------"));
                        backendLogParam.logTime = Buildins.function().fromString(timestampService.timestamp(), Long.class); 
                        backendLogParam.reqMethod = GlobalContext.getSessionVariable().httpRequest.requestMethod; 
                        backendLogParam.reqPath = "/api/lcplogics/trainResultSync"; 
                        backendLogParam.url = GlobalContext.getSessionVariable().httpRequest.requestURL; 
                        backendLogParam.responseTime = (Buildins.function().fromString(timestampService.timestamp(), Long.class) - Buildins.function().fromString(reqTime, Long.class)); 
                        backendLogParam.statusCode = GlobalContext.getSessionVariable().httpResponse.status; 
                        backendLogParam.serviceName = "短信通知服务"; 
                        backendLogParam.errorCode = result.resultCode; 
                        backendLogParam.userUniqueId = decPh; 
                        backendLogParam.eventDataStr = GlobalContext.getSessionVariable().httpRequest.body; 
                        backendLogParam.clientIp = GlobalContext.getSessionVariable().httpRequest.remoteIp; 
                        backendLogParam.traceId = getTraIdService.getTraId(); 

                        logParam.reqMethod = backendLogParam.reqMethod; 
                        logParam.reqPath = backendLogParam.reqPath; 
                        logParam.url = backendLogParam.url; 
                        logParam.protocol = backendLogParam.protocol; 
                        logParam.traceId = backendLogParam.traceId; 
                        logParam.statusCode = LogicCallUtils.toDependenceType((backendLogParam.statusCode)); 

                        logParam.serviceName = backendLogParam.serviceName; 
                        logParam.errorCode = backendLogParam.errorCode; 
                        logParam.userUniqueId = backendLogParam.userUniqueId; 
                        logParam.userUniqueIdType = backendLogParam.userUniqueIdType; 
                        logParam.eventDataStr = backendLogParam.eventDataStr; 
                        logParam.responseTime = backendLogParam.responseTime; 
                        logParam.clientIp = backendLogParam.clientIp; 
                        logParam.event = "resultSync"; 
                        logParam.eventName = "结果同步"; 

                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型训练结果同步接口：埋点参数logParam是--")).append(Buildins.function().toString(logParam)).toString()));
                        logApi.log(logParam);
                        LCAP_LOGGER.info(Buildins.function().toString("模型训练结果同步接口：埋点结束------------------------------"));
                    } 

                } else {
                } 

            } else {
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString("训练失败，删除模型训练数据，提示训练失败，重新发起训练"));
            delModelAndUpdateCollectionProcessCustomizeService.delModelAndUpdateCollectionProcess(userid, vo.body.taskId);
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                automaticTrainingCustomizeService.automaticTraining(head.userModelSet.userId);
            } else {
            } 

        } 

        result.resultCode = "0"; 
        result.msg = "成功"; 

        return result;
    } 

}
