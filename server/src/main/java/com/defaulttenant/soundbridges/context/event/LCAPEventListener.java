package com.defaulttenant.soundbridges.context.event;

/**
 * 低代码监听器
 *
 * @param <T>
 */
public interface LCAPEventListener<T extends LCAPEvent> {
    void handleEvent(T lcapEvent);
}