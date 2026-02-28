package com.defaulttenant.soundbridges.context.event.file.data;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.WatchEvent;

public abstract class IDataService<Data> {

    private final Logger logger = LoggerFactory.getLogger(IDataService.class);

    protected Data data;
    /**
     * 状态, 默认为INITIALIZING
     */
    protected volatile State state = State.INITIALIZING;

    public enum State {
        /**
         * 初始化中
         */
        INITIALIZING,

        /**
         * 已就绪
         */
        READY,

        /**
         * 失败
         */
        FAILED
    }

    public abstract Data loadData(String fileName, WatchEvent.Kind<?> kind)  throws Exception;

    /**
     * 如果数据在INITIALIZING，需要等待READY状态，才可以返回
     */
    public Data getData(int maxAttempts){
        checkState(maxAttempts);
        return data;
    }

    public void checkState(int maxAttempts) {
        while (!isReady()) {
            // 如果失败，快速失败，具体实现也可由子类复写
            if (isFailed()) {
                handleInitializeFailed();
            }
            try {
                if (maxAttempts-- <= 0) {
                    // 获取失败，超时处理，默认只打印日志，返回旧数据，如需抛出异常，由子类重写即可
                    handleGetDataTimeout();
                    break;
                }
                Thread.sleep(500);
            } catch (InterruptedException e) {
                logger.error("fetch data error", e);
            }
        }
    }

    protected void handleInitializeFailed() {
        throw new RuntimeException("数据初始化失败");
    }


    protected void handleGetDataTimeout() {
        logger.error("data retrieval failed, timeout");
    }

    /**
     * 获取数据，忽略是否是最新的
     */
    public Data getDataInstantly(){return data;};


    protected void refreshData(Data data) {
        this.data = data;
    }

    public boolean isReady() {
        return this.state == State.READY;
    }

    public boolean isFailed() {
        return this.state == State.FAILED;
    }


}
