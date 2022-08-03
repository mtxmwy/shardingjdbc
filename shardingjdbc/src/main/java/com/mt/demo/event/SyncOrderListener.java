package com.mt.demo.event;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@AllArgsConstructor
@Component
public class SyncOrderListener {
    /**
     * 金额修改事件监听器
     *
     * @param order2H5MallEvent
     */
    @Async
    @Order
    @TransactionalEventListener(value = updateOrder2H5MallEvent.class,fallbackExecution = true)
    public void syncOrderDebtStatus(updateOrder2H5MallEvent order2H5MallEvent) {
        log.info("监听到同步到商城:{}", order2H5MallEvent);

    }
}
