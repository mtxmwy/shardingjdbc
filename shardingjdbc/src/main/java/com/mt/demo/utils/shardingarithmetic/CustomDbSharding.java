package com.mt.demo.utils.shardingarithmetic;

import com.mt.demo.tenant.TenantContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingAlgorithm;
import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingValue;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @Description TODO
 */
@Slf4j
public class CustomDbSharding implements HintShardingAlgorithm<Long> {
    @Override
    public Collection<String> doSharding(Collection collection, HintShardingValue hintShardingValue) {

        log.info("CustomDbSharding->{}",hintShardingValue);
        Integer tenantId = TenantContextHolder.getTenantId();
        System.out.println("tenantId:"+tenantId);
        System.out.println("collection=" + collection);
        System.out.println("hintShardingValue=" + hintShardingValue);

        //if (value <= 0) throw new UnsupportedOperationException("preciseShardingValue is null");

        List<String> names = new ArrayList<>();
        for (Object o : collection) {
            String availableTargetName = o.toString();
            if (availableTargetName.endsWith(tenantId.toString())) {
                names.add(availableTargetName);
                return names;
            }
        }

        throw new UnsupportedOperationException();
    }

    @Override
    public String getType() {
        return null;
    }


    @Override
    public void init() {

    }
}
