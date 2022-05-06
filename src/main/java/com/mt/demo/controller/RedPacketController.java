package com.mt.demo.controller;


import com.mt.demo.common.BaseResponse;
import com.mt.demo.common.StatusCode;
import com.mt.demo.model.RedPacketDto;
import com.mt.demo.service.IRedPacketService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("red/packet")
@Log4j2
public class RedPacketController {

    @Autowired
    private IRedPacketService redPacketService;

    @RequestMapping(value = "/hand/out",method = RequestMethod.POST,consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public BaseResponse handOut(@Validated @RequestBody RedPacketDto dto, BindingResult result){
        if (result.hasErrors()) {
            return new BaseResponse(StatusCode.InvalidParams);
        }
        BaseResponse response = new BaseResponse(StatusCode.Success);

        try {
            String redId = redPacketService.handOut(dto);
            response.setData(redId);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("发红包发生异常： dto={}",dto,e.fillInStackTrace());
            response = new BaseResponse(StatusCode.Fail.getCode(),e.getMessage());
        }

        return response;
    }

    @RequestMapping(value = "/rob",method = RequestMethod.GET)
    public BaseResponse rob(@RequestParam Integer userId,@RequestParam String redId){
        BaseResponse response = new BaseResponse(StatusCode.Success);
        try {
            BigDecimal result = redPacketService.rob(userId, redId);
            if(null != result){
                response.setData(result);
            }else{
                response = new BaseResponse(StatusCode.Fail.getCode(),"红包已被抢完!");
            }
        } catch (Exception e) {
            log.error("抢红包发生异常：userId={} redId={}",userId,redId,e.fillInStackTrace());
        }

        return response;
    }

}
