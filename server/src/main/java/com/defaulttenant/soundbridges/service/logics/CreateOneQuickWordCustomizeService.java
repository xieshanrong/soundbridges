package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateContentEntity; 
import com.defaulttenant.soundbridges.domain.entities.QuickCateEntity; 
import com.defaulttenant.soundbridges.service.entities.QuickCateContentEntityService; 
import com.defaulttenant.soundbridges.service.entities.QuickCateEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOneQuickWordCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QuickCateEntityService quickCateEntityService;

    @Autowired
    private QuickCateContentEntityService quickCateContentEntityService;

    public void createOneQuickWord() {
        LambdaParamWrapper<QuickCateEntity> res = new LambdaParamWrapper<>(new QuickCateEntity());
        res.param = quickCateEntityService.create(Buildins.function().newWithInitiation(new QuickCateEntity(), _bean1 -> {
    _bean1.createUId = GlobalContext.getSessionVariable().currentUser.userId; 
    _bean1.cateName = "日常用语"; 
} )); 
        quickCateContentEntityService.batchCreate(Buildins.function().newWithInitiation(new ArrayList<QuickCateContentEntity>(), _list1 -> {
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "你好，我需要帮助"; 
    _bean2.cateId = res.param.id; 
} ));
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "你可以直接说，我手机能看到"; 
    _bean2.cateId = res.param.id; 
} ));
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "请问这个多少钱？"; 
    _bean2.cateId = res.param.id; 
} ));
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "请问这里怎么走？"; 
    _bean2.cateId = res.param.id; 
} ));
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "问题已解决，辛苦您啦"; 
    _bean2.cateId = res.param.id; 
} ));
    _list1.add(Buildins.function().newWithInitiation(new QuickCateContentEntity(), _bean2 -> {
    _bean2.content = "谢谢帮助，祝您工作顺利"; 
    _bean2.cateId = res.param.id; 
} ));
} ));
        return ;
    } 

}
