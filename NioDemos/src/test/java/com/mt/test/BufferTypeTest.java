package com.mt.test;

import com.crazymakercircle.util.Logger;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import org.junit.Test;

import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;


public class BufferTypeTest {

    final static Charset UTF_8 = Charset.forName("UTF-8");

    @Test
    public void testHeapBuffer(){
        ByteBuf heapBuf = ByteBufAllocator.DEFAULT.heapBuffer();
        heapBuf.writeBytes("mtmt".getBytes(UTF_8));

        if (heapBuf.hasArray()) {
            byte[] array = heapBuf.array();

            Logger.info("arrayOffset:{}",heapBuf.arrayOffset());
            int offset = heapBuf.arrayOffset() + heapBuf.readerIndex();

            int length = heapBuf.readableBytes();
            Logger.info(new String(array,offset,length,UTF_8));
        }
        heapBuf.release();
    }

    @Test
    public void testSlice(){
        ByteBuf buffer = ByteBufAllocator.DEFAULT.buffer(9,100);
        Logger.info("动作：分配ByteBuf(9,100)",buffer);
        buffer.writeBytes(new byte[]{1,2,3,4});
        Logger.info("动作：写入4个字节（1,2,3,4）",buffer);
        ByteBuf slice = buffer.slice();
        Logger.info("动作：切片 slice",slice);


        CompositeByteBuf cbuf = Unpooled.compositeBuffer();


    }
}
