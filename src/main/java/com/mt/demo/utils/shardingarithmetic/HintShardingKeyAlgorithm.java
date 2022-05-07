package com.mt.demo.utils.shardingarithmetic;

import com.mt.demo.tenant.TenantContextHolder;
import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingAlgorithm;
import org.apache.shardingsphere.sharding.api.sharding.hint.HintShardingValue;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * @Description TODO
 */
public class HintShardingKeyAlgorithm implements HintShardingAlgorithm {
    @Override
    public Collection<String> doSharding(Collection collection, HintShardingValue hintShardingValue) {
        Integer tenantId = TenantContextHolder.getTenantId();
        System.out.println("tenantId:"+tenantId);
        System.out.println("collection=" + collection);
        System.out.println("hintShardingValue=" + hintShardingValue);

        //if (value <= 0) throw new UnsupportedOperationException("preciseShardingValue is null");

        List<String> names = new ArrayList<>();
//        for (String availableTargetName : collection) {
//            if (availableTargetName.endsWith(tenantId.toString())) {
//                names.add(availableTargetName);
//                return names;
//            }
//        }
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
