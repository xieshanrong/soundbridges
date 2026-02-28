package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.ModelRspStructure; 
import com.defaulttenant.soundbridges.domain.structure.NewCallReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.QueryPersonalModelCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryPersonalModelCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private QueryPersonalModelCustomizeServiceMapper queryPersonalModelCustomizeServiceMapper;

    public ModelRspStructure queryPersonalModel(NewCallReqStructure vo) {
        String model = "";
        String phAes = "";
        List<AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8> modelList = new ArrayList<>();
        AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8 headModel = new AnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8();
        ModelRspStructure result = new ModelRspStructure();
        if (Buildins.function().hasValue(vo.phone)) {
            phAes = aesEncService.aesEnc(vo.phone); 
            modelList = queryPersonalModelCustomizeServiceMapper.getAnonymousStructure_93AB8864413320DF977CAE69DF8AD8C8(phAes); 
            if ((Buildins.function().length(modelList).compareTo(0L) > 0)) {
                headModel = Buildins.function().listHead(modelList); 
                if (Buildins.function().hasValue(headModel.userModelSet.modelId)) {
                    model = headModel.userModelSet.modelId; 
                    result.model = model; 
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
