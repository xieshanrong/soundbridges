package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65; 
import com.defaulttenant.soundbridges.repository.GetBlessingRecordsPageDataCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetBlessingRecordsPageDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetBlessingRecordsPageDataCustomizeServiceMapper getBlessingRecordsPageDataCustomizeServiceMapper;

    public AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65 getBlessingRecordsPageData(Long page, Long size, Long blessingRecordId) {
        String userId = "";
        AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65 result = new AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getBlessingRecordsPageData入参page：")).append(Buildins.function().toString(page)).append(Buildins.function().toString(",size：")).append(Buildins.function().toString(size)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).toString()));
        if (Buildins.function().hasValue(blessingRecordId)) {
            result = Buildins.function().createListPage(getBlessingRecordsPageDataCustomizeServiceMapper.getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(page, size, userId, blessingRecordId), getBlessingRecordsPageDataCustomizeServiceMapper.countAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF(page, size, userId, blessingRecordId).intValue(), AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65.class); 
        } else {
            result = Buildins.function().createListPage(getBlessingRecordsPageDataCustomizeServiceMapper.getAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF1(page, size, userId), getBlessingRecordsPageDataCustomizeServiceMapper.countAnonymousStructure_AD5634DEC7C45BE7282943B31BABD3DF1(page, size, userId).intValue(), AnonymousStructure_22A5CD04CAA025E4E89B1C2D21AE0E65.class); 
        } 

        return result;
    } 

}
