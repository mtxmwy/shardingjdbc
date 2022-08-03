package com.mt.demo;

public interface Observer {
    String getName();

    /**
     * 通知更新方法
     *
     * @param msg
     */
    public void update(String msg);
}
