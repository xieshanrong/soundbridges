package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTrainingDataEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4A48208A4596984A2D3A7247CE86F409; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C; 
import com.defaulttenant.soundbridges.repository.FetchTrainingDataCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundTrainingDataEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class FetchTrainingDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FetchTrainingDataCustomizeServiceMapper fetchTrainingDataCustomizeServiceMapper;

    @Autowired
    private SoundTrainingDataEntityService soundTrainingDataEntityService;

    public void fetchTrainingData() {
        List<AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C> userList = new ArrayList<>();
        Map<String, List<AnonymousStructure_DDEDAADFD591D622D6CA9AFAA9429F8C>> userMap = new HashMap<>();
        List<String> newUserList = new ArrayList<>();
        List<AnonymousStructure_4A48208A4596984A2D3A7247CE86F409> fileUpload = new ArrayList<>();
        List<SoundTrainingDataEntity> poList = new ArrayList<>();
        SoundTrainingDataEntity po = new SoundTrainingDataEntity();
        Long total = 0L;
        userList = fetchTrainingDataCustomizeServiceMapper.getSql1(); 
        userMap = Buildins.function().listGroupBy(userList, (item) -> item.userid); 
        newUserList = Buildins.function().mapKeys(userMap); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("通用模型训练抓取userid为：")).append(Buildins.function().toString(JacksonUtils.toJson(newUserList))).toString()));
        for (Long index = 0L; index < newUserList.size(); index++) {
            String item = newUserList.get(index.intValue());
            fileUpload = fetchTrainingDataCustomizeServiceMapper.getSql2(item); 
            poList = Buildins.function().newWithInitiation(new ArrayList<SoundTrainingDataEntity>(), _list1 -> {}); 
            for (Long index1 = 0L; index1 < fileUpload.size(); index1++) {
                LambdaParamWrapper<AnonymousStructure_4A48208A4596984A2D3A7247CE86F409> item1 = new LambdaParamWrapper<>(fileUpload.get(index1.intValue()));
                po = Buildins.function().newWithInitiation(new SoundTrainingDataEntity(), _bean1 -> {
    _bean1.uploadId = item1.param.uploadId; 
    _bean1.contentId = item1.param.contentId; 
    _bean1.userid = item1.param.userid; 
} ); 
                Buildins.function().add(poList, Buildins.function().clone(po));
            } 

            if ((Buildins.function().length(poList).compareTo(0L) > 0)) {
                soundTrainingDataEntityService.batchCreate(poList);
            } else {
            } 

            total = (total + Buildins.function().length(poList)); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("通用模型训练抓取总条数为：")).append(Buildins.function().toString(total)).toString()));
        return ;
    } 

}
