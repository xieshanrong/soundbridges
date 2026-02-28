package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.CloudDiskRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DeleteCloudDiskRecordByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CloudDiskRecordEntityService cloudDiskRecordEntityService;

    public void deleteCloudDiskRecordByUserId() {
        String userId = "";
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        cloudDiskRecordEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userId)));
        return ;
    } 

}
