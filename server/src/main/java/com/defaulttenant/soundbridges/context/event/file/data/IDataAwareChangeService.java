package com.defaulttenant.soundbridges.context.event.file.data;

import com.defaulttenant.soundbridges.context.event.LCAPEventAsyncListener;
import com.defaulttenant.soundbridges.context.event.file.FileEvent;
import com.defaulttenant.soundbridges.context.event.file.FileEventManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;

public abstract class IDataAwareChangeService<Data> extends IDataService<Data> implements InitializingBean, DisposableBean, LCAPEventAsyncListener<FileEvent> {
    private final Logger logger = LoggerFactory.getLogger(IDataAwareChangeService.class);

    /**
     * 是否需要在bean初始化后执行，默认是true
     *
     * @return true:执行，false:不执行
     */
    protected boolean executeAfterBeanCreation() {
        return true;
    }

    /**
     * 热加载后是否需要通过 ApplicationRunner 再次执行，配置文件监听相关默认不执行，否则会导致同一事件触发两次
     *
     * @return true:执行，false:不执行
     */
    protected boolean executeAfterHotswap() {
        return false;
    }

    @Override
    public synchronized void handleEvent(FileEvent fileEvent) {
        String fileName = fileEvent.getFileName();
        WatchEvent.Kind<?> kind = fileEvent.getKind();
        logger.info("fileName[{}],event[{}], changed, start reloading", fileName, kind);
        state = State.INITIALIZING;
        try {
            refreshData(loadData(fileName, kind));
        } catch (Exception e) {
            state = State.FAILED;
            logger.error("fileName[{}],event[{}], reload failed", fileName, kind, e);
            return;
        }
        state = State.READY;
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        Path watchPath = watchPath();
        if (watchPath == null || watchPath.getFileName() == null) {
            logger.info("DataAwareChangeService watchPath is null, not need register");
        } else {
            FileEventManager.register(watchPath(), this);
        }

        // 是否在bean初始化后执行，默认是true
        if (!executeAfterBeanCreation()) {
            return;
        }
        // 异步初始化，比较耗时的操作可以异步执行
        if (asyncInit()) {
            FileEventManager.getFileEventHandleTaskExecutor().execute(() -> initData(watchPath));
        } else {
            initData(watchPath);
        }
    }

    private void initData(Path watchPath) {
        try {
            String watchFileName = watchPath == null || watchPath.getFileName() == null ? "" : watchPath.getFileName().toString();
            refreshData(loadData(watchFileName, StandardWatchEventKinds.ENTRY_CREATE));
        } catch (Exception e) {
            logger.error("数据初始化失败", e);
            state = State.FAILED;
            return;
        }
        state = State.READY;
    }

    /**
     * 是否异步初始化，默认为false
     *
     * @return true: 异步，false: 同步
     */
    protected boolean asyncInit() {
        return false;
    }

    /**
     * 只能监听文件夹
     *
     * @return
     * @throws IOException
     */
    public abstract Path watchPath() throws IOException;

    @Override
    public void destroy() throws Exception {
        FileEventManager.unregister(this);
    }

}