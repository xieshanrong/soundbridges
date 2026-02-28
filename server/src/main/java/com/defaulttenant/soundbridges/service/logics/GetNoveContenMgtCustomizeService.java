package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.IsReadEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_17150A274030F4EBA786476EFFFEA057; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D; 
import com.defaulttenant.soundbridges.repository.GetNoveContenMgtCustomizeServiceMapper; 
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
public class GetNoveContenMgtCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNoveContenMgtCustomizeServiceMapper getNoveContenMgtCustomizeServiceMapper;

    public List<AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C> getNoveContenMgt(Long chapterId, Long contenIndex) {
        List<AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE> list = new ArrayList<>();
        Boolean isRead = false;
        String userId = "";
        List<AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C> formatList = new ArrayList<>();
        List<AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C> result = new ArrayList<>();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        list = getNoveContenMgtCustomizeServiceMapper.getSql1(chapterId, userId); 
        for (Long index = 0L; index < list.size(); index++) {
            LambdaParamWrapper<AnonymousStructure_7503F9DDC3314CFA53F68147410DCEDE> item = new LambdaParamWrapper<>(list.get(index.intValue()));
            Buildins.function().add(formatList, Buildins.function().newWithInitiation(new AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C(), _bean1 -> {
    _bean1.novelContent = Buildins.function().newWithInitiation(new AnonymousStructure_BF368B04FA612EEDC7E86FBC878FC63D(), _bean2 -> {
    _bean2.id = item.param.id; 
    _bean2.roleName = item.param.roleName; 
    _bean2.isRead = item.param.isRead; 
    _bean2.chapterId = item.param.chapterId; 
    _bean2.updatedTime = item.param.updated_timeupdated_time; 
    _bean2.sort = item.param.sort; 
    _bean2.content = item.param.content; 
    _bean2.contentRole = item.param.contentRole; 
} ); 
    _bean1.materialRecordFrequency = Buildins.function().newWithInitiation(new AnonymousStructure_17150A274030F4EBA786476EFFFEA057(), _bean2 -> {
    _bean2.id = item.param.materialRecordFrequencyId; 
    _bean2.frequency = item.param.frequency; 
    _bean2.userId = item.param.userId; 
    _bean2.recordDuration = item.param.recordDuration; 
    _bean2.updatedTime = item.param.updatedTime; 
    _bean2.pinyin = item.param.pinyin; 
} ); 
} ));
        } 

        if (Buildins.function().hasValue(contenIndex)) {
        } else {
            contenIndex = 0L; 
        } 

        for (Long index = 0L; index < formatList.size(); index++) {
            AnonymousStructure_2DD5882270AD450F0AA33CAB127C722C item = formatList.get(index.intValue());
            if (((contenIndex.compareTo(1L) <= 0) || (index.compareTo(contenIndex) > 0))) {
                if ((Buildins.function().equals(item.novelContent.isRead, IsReadEnumEnum.FIELD_1))) {
                    Buildins.function().add(result, item);
                    isRead = true; 
                    break; 
                } else {
                    Buildins.function().add(result, item);
                } 

            } else {
            } 

        } 

        if (isRead) {
        } else {
            Buildins.function().clear(result, "deep");
        } 

        return result;
    } 

}
