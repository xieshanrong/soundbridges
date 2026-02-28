package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C7DBFAFA163BF982885CE167662EB218; 
import com.defaulttenant.soundbridges.repository.UpdateUserModelSetCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserModelSetEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateUserModelSetCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UpdateUserModelSetCustomizeServiceMapper updateUserModelSetCustomizeServiceMapper;

    @Autowired
    private UserModelSetEntityService userModelSetEntityService;

    @Autowired
    private DeleteUserModelByUserIdCustomizeService deleteUserModelByUserIdCustomizeService;

    public void updateUserModelSet(String userid) {
        List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> UserModelSetList = new ArrayList<>();
        List<AnonymousStructure_C7DBFAFA163BF982885CE167662EB218> IsUserModelSetList = new ArrayList<>();
        List<UserModelSetEntity> IsUserModelSetList1 = new ArrayList<>();
        UserModelSetEntity model = new UserModelSetEntity();
        UserModelSetList = updateUserModelSetCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(userid); 
        if (Buildins.function().hasValue(UserModelSetList)) {
            if ((Buildins.function().equals(Buildins.function().length(UserModelSetList), 5L))) {
                model = Buildins.function().listHead(UserModelSetList).userModelSet; 
                userModelSetEntityService.delete(model.id);
                deleteUserModelByUserIdCustomizeService.deleteUserModelByUserId(model.modelId);
            } else {
            } 

            IsUserModelSetList = Buildins.function().listFilter(UserModelSetList, (item) -> (Buildins.function().equals(item.userModelSet.isUse, IsUseEnumEnum.FIELD_1))); 
            for (Long index = 0L; index < IsUserModelSetList.size(); index++) {
                AnonymousStructure_C7DBFAFA163BF982885CE167662EB218 item = IsUserModelSetList.get(index.intValue());
                item.userModelSet.isUse = IsUseEnumEnum.FIELD_0; 
                Buildins.function().add(IsUserModelSetList1, Buildins.function().clone(item.userModelSet));
            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("训练结果同步看看list：")).append(Buildins.function().toString(IsUserModelSetList1)).toString()));
            if (Buildins.function().hasValue(IsUserModelSetList1)) {
                userModelSetEntityService.batchUpdate(IsUserModelSetList1, null);
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
