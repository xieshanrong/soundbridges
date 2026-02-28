package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.AddCateContentObjStructure; 
import com.defaulttenant.soundbridges.domain.structure.AddCateQuickObjStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B561AB736CD1EC0FD80D47EA59865AF; 
import com.defaulttenant.soundbridges.repository.QueryCateContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryCateContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryCateContentCustomizeServiceMapper queryCateContentCustomizeServiceMapper;

    public List<AddCateQuickObjStructure> queryCateContent() {
        List<AnonymousStructure_8B561AB736CD1EC0FD80D47EA59865AF> res = new ArrayList<>();
        List<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3> list = new ArrayList<>();
        Long cateId = 0L;
        LambdaParamWrapper<List<AddCateContentObjStructure>> setList = new LambdaParamWrapper<>(new ArrayList<>());
        List<AddCateQuickObjStructure> result = new ArrayList<>();
        res = queryCateContentCustomizeServiceMapper.getAnonymousStructure_8B561AB736CD1EC0FD80D47EA59865AF(GlobalContext.getSessionVariable().currentUser); 
        if ((Buildins.function().length(res).compareTo(0L) > 0)) {
            for (Long index = 0L; index < res.size(); index++) {
                LambdaParamWrapper<AnonymousStructure_8B561AB736CD1EC0FD80D47EA59865AF> item = new LambdaParamWrapper<>(res.get(index.intValue()));
                Buildins.function().clear(setList.param, "deep");
                cateId = Buildins.function().clone(item.param.quickCate.id); 
                list = queryCateContentCustomizeServiceMapper.getAnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3(cateId); 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    for (Long index1 = 0L; index1 < list.size(); index1++) {
                        LambdaParamWrapper<AnonymousStructure_637D3E7DC570C7881EF5EBA72531E0C3> item1 = new LambdaParamWrapper<>(list.get(index1.intValue()));
                        Buildins.function().add(setList.param, Buildins.function().newWithInitiation(new AddCateContentObjStructure(), _bean1 -> {
    _bean1.id = item1.param.quickCateContent.id; 
    _bean1.content = item1.param.quickCateContent.content; 
    _bean1.cateId = item1.param.quickCateContent.cateId; 
} ));
                    } 

                    Buildins.function().add(result, Buildins.function().newWithInitiation(new AddCateQuickObjStructure(), _bean1 -> {
    _bean1.cateId = item.param.quickCate.id; 
    _bean1.name = item.param.quickCate.cateName; 
    _bean1.contentList = Buildins.function().clone(setList.param); 
} ));
                } else {
                    Buildins.function().add(result, Buildins.function().newWithInitiation(new AddCateQuickObjStructure(), _bean1 -> {
    _bean1.cateId = item.param.quickCate.id; 
    _bean1.name = item.param.quickCate.cateName; 
    _bean1.contentList = null; 
} ));
                } 

            } 

        } else {
        } 

        return result;
    } 

}
