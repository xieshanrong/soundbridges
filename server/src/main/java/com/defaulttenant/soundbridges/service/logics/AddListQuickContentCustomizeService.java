package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A; 
import com.defaulttenant.soundbridges.repository.AddListQuickContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QuickCateContentEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AddListQuickContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AddListQuickContentCustomizeServiceMapper addListQuickContentCustomizeServiceMapper;

    @Autowired
    private QuickCateContentEntityService quickCateContentEntityService;

    public String addListQuickContent(List<String> QuickContentList, String groupparam) {
        List<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> contentList = new ArrayList<>();
        List<Long> delList = new ArrayList<>();
        List<QuickCateContentEntity> newAddList = new ArrayList<>();
        List<Long> cateList = new ArrayList<>();
        String result = "";
        if (Buildins.function().hasValue(groupparam)) {
            if (Buildins.function().hasValue(QuickContentList)) {
                contentList = addListQuickContentCustomizeServiceMapper.getAnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A(groupparam); 
                for (Long index = 0L; index < contentList.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_EC86AF7D4DCCF5E168F9FC75BAA61A0A> item = new LambdaParamWrapper<>(contentList.get(index.intValue()));
                    Buildins.function().add(delList, item.param.quickCateContent.id);
                    if (Buildins.function().contains(cateList, item.param.quickCate.id)) {
                    } else {
                        Buildins.function().add(cateList, item.param.quickCate.id);
                        for (Long index1 = 0L; index1 < QuickContentList.size(); index1++) {
                            LambdaParamWrapper<String> item1 = new LambdaParamWrapper<>(QuickContentList.get(index1.intValue()));
                            Buildins.function().add(newAddList, Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean1 -> {
    _bean1.content = item1.param; 
    _bean1.cateId = item.param.quickCate.id; 
} ));
                        } 

                    } 

                } 

                if (Buildins.function().hasValue(delList)) {
                    quickCateContentEntityService.batchDelete(delList);
                } else {
                } 

                if (Buildins.function().hasValue(newAddList)) {
                    quickCateContentEntityService.batchCreate(newAddList);
                } else {
                } 

                result = "操作成功"; 
            } else {
                result = "无操作数据"; 
            } 

        } else {
            result = "查无内容修改"; 
        } 

        return result;
    } 

}
