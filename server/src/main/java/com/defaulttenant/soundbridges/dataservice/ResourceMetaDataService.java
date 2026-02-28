package com.defaulttenant.soundbridges.dataservice;

import com.defaulttenant.soundbridges.context.event.file.data.IDataAwareChangeService;
import com.defaulttenant.soundbridges.task.permission.model.DeployPermissionPack;
import com.defaulttenant.soundbridges.task.permission.model.DeployResourceMetaData;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.util.ArrayList;
import java.util.List;

@Service
public class ResourceMetaDataService extends IDataAwareChangeService<List<DeployResourceMetaData>> {

    private final Logger logger = LoggerFactory.getLogger(ResourceMetaDataService.class);

    @Override
    public List<DeployResourceMetaData> loadData(String fileName, WatchEvent.Kind<?> kind) {
        logger.info("start load resource meta data, fileName:{}",fileName);
        List<DeployResourceMetaData> deployResourceMetaData = getResourceMetaData();
        logger.info("load resource meta data finished");
        return deployResourceMetaData;
    }

    @Override
    public Path watchPath() throws IOException {
        return FileDataUtils.buildWatcherPath("permission");
    }

    public List<DeployResourceMetaData> getResourceMetaData() {
        List<DeployResourceMetaData> resourceMetaData = new ArrayList<>();
        DeployPermissionPack deployPermissionPack = FileDataUtils.buildPermissionPack();
        if (deployPermissionPack == null) {
            return resourceMetaData;
        }
        List<DeployResourceMetaData> resourceMetaDataCollect = deployPermissionPack.getResourceMetaDataCollect();
        if (resourceMetaDataCollect == null) {
            return resourceMetaData;
        }
        return resourceMetaDataCollect;
    }
}
