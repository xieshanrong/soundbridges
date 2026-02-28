package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1C7D5328A81B04ABCEDDF2381D1B7430; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfQueryUserModelsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfStartTrainingStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.QueryUserModelsRspStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.GeneralModelTrainingCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GeneralModelTrainingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GeneralModelTrainingCustomizeServiceMapper generalModelTrainingCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private QueryUserModelsRequestCustomizeService queryUserModelsRequestCustomizeService;

    @Autowired
    private StartTrainingRequestCustomizeService startTrainingRequestCustomizeService;

    @Autowired
    private AddGeneralModelCustomizeService addGeneralModelCustomizeService;

    public String generalModelTraining() {
        String ph = "";
        String enPh = "";
        ApiReturnOfQueryUserModelsStructure queryUserModelRsp = new ApiReturnOfQueryUserModelsStructure();
        List<QueryUserModelsRspStructure> modelList = new ArrayList<>();
        List<QueryUserModelsRspStructure> filterModel = new ArrayList<>();
        String model = "";
        List<AnonymousStructure_1C7D5328A81B04ABCEDDF2381D1B7430> list = new ArrayList<>();
        ApiReturnOfStartTrainingStructure rsp = new ApiReturnOfStartTrainingStructure();
        String result = "";
        list = generalModelTrainingCustomizeServiceMapper.getAnonymousStructure_1C7D5328A81B04ABCEDDF2381D1B7430(); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            ph = naslConfigurationComponent.getCustomConfig("generalModelPh"); 
            enPh = aesEncService.aesEnc(ph); 
            queryUserModelRsp = queryUserModelsRequestCustomizeService.queryUserModelsRequest(enPh); 
            if ((Buildins.function().equals(queryUserModelRsp.code, 0L))) {
                modelList = queryUserModelRsp.body.results; 
                filterModel = Buildins.function().listFilter(modelList, (item) -> (Buildins.function().equals(item.modelType, 1L))); 
                if ((Buildins.function().length(filterModel).compareTo(0L) > 0)) {
                    model = Buildins.function().listHead(filterModel).id; 
                    rsp = startTrainingRequestCustomizeService.startTrainingRequest(enPh, model, "通用模型训练"); 
                    if ((Buildins.function().equals(rsp.code, 0L))) {
                        addGeneralModelCustomizeService.addGeneralModel("通用模型训练", null, rsp.body.taskId, null, null);
                        result = "发起模型训练成功"; 
                    } else {
                        result = "发起模型训练失败"; 
                    } 

                } else {
                    result = "无基准模型"; 
                } 

            } else {
                result = "基准模型查询失败"; 
            } 

        } else {
            result = "通用模型数据为空，请先拉取数据"; 
        } 

        return result;
    } 

}
