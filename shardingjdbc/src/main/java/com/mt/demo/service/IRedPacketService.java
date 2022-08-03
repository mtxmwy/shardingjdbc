package com.mt.demo.service;

import com.mt.demo.model.RedPacketDto;

import java.math.BigDecimal;

public interface IRedPacketService {

    String handOut(RedPacketDto dto) throws  Exception;

    BigDecimal rob(Integer userId, String redId) throws Exception;
}
