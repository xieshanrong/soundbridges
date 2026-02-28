package com.defaulttenant.soundbridges.task.permission;

import com.defaulttenant.soundbridges.iam.permission.AppStartPermissionDataService;
import com.defaulttenant.soundbridges.service.entities.*;
import com.defaulttenant.soundbridges.task.permission.model.*;
import com.defaulttenant.soundbridges.repository.entities.*;
import com.defaulttenant.soundbridges.domain.entities.*;
import com.defaulttenant.soundbridges.service.logics.*;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.context.event.file.data.IDataAwareChangeService;
import com.defaulttenant.soundbridges.util.FileDataUtils;
import com.defaulttenant.soundbridges.context.event.file.FileEvent;
import com.defaulttenant.soundbridges.context.event.file.FileEventManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.util.*;
import java.util.stream.Collectors;

/**
* 应用启动时权限数据上报任务类
*
* @author sys
* @since 2.22
*/
@Component
public class AppStartPermissionTask extends IDataAwareChangeService<Void> implements ApplicationRunner{

    Logger log = LoggerFactory.getLogger(AppStartPermissionTask.class);

    @Resource
    private AppStartPermissionDataService permissionDataService;


    public void handlePermissionData() throws Exception {
        long begin = System.currentTimeMillis();
        log.info("处理权限数据开始----->>>");
        // 1. 构建权限数据包
        DeployPermissionPack permissionPack = null;
        try {
            permissionPack = FileDataUtils.buildPermissionPack();
        } catch (Exception e) {
            log.error("构建权限数据包失败", e);
            throw new RuntimeException("构建权限数据包失败", e);
        }
        if (permissionPack == null) {
            log.warn("获取权限数据为空，不进行上报处理");
            return;
        }
        // 2. 执行默认权限数据上报逻辑
        // 如果没有扩展实现 就走默认上报权限的逻辑
        permissionDataService.permissionDataProcess(permissionPack);
        log.info("处理权限数据结束。 耗时: {} ms", System.currentTimeMillis() - begin);
    }

    @Override
    public Void loadData(String fileName, WatchEvent.Kind<?> kind) throws Exception {
        handlePermissionData();
        return null;
    }

    @Override
    public Path watchPath() throws IOException {
        return FileDataUtils.buildWatcherPath("permission");
    }

    @Override
    protected void handleGetDataTimeout() {
        throw new RuntimeException("权限数据正在初始化中，请稍后刷新页面重试");
    }

    @Override
    protected void handleInitializeFailed() {
        throw new RuntimeException("权限数据初始化失败，请查看系统日志");
    }

    @Override
    protected boolean asyncInit() {
       return FileDataUtils.enableResourceHotReload();
    }


    @Override
    public void run(ApplicationArguments args) throws Exception {
        FileEvent permissionFileEvent = new FileEvent("permission", StandardWatchEventKinds.ENTRY_CREATE);
        if (asyncInit()) {
            FileEventManager.getFileEventHandleTaskExecutor().execute(() -> handleEvent(permissionFileEvent));
        } else {
            handleEvent(permissionFileEvent);
        }
    }

    @Override
    public boolean executeAfterBeanCreation() {
        return false;
    }
}
