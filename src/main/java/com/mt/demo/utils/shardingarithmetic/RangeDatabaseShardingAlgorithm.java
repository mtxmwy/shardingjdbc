package com.mt.demo.utils.shardingarithmetic;

import com.mt.demo.tenant.TenantContextHolder;
import org.apache.shardingsphere.api.sharding.standard.PreciseShardingAlgorithm;
import org.apache.shardingsphere.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.api.sharding.standard.RangeShardingAlgorithm;
import org.apache.shardingsphere.api.sharding.standard.RangeShardingValue;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class RangeDatabaseShardingAlgorithm implements RangeShardingAlgorithm<Long> {





    @Override
    public Collection<String> doSharding(Collection<String> collection, RangeShardingValue<Long> rangeShardingValue) {
        Integer tenantId = TenantContextHolder.getTenantId();
        System.out.println("tenantId:"+tenantId);

        //if (value <= 0) throw new UnsupportedOperationException("preciseShardingValue is null");

        List<String> names = new ArrayList<>();
        for (String availableTargetName : collection) {
            if (availableTargetName.endsWith(tenantId.toString())) {
                names.add(availableTargetName);
                return names;
            }
        }
        throw new UnsupportedOperationException();
    }
}
