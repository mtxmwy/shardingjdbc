package com.crazymakercircle.NettyDemo;

import com.crazymakercircle.NettyDemoConfig;
import com.crazymakercircle.util.Logger;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;

/**
 * @Description TODO
 */
public class NettyDiscardServer {
    private final int serverPort;
    ServerBootstrap b = new ServerBootstrap();

    public NettyDiscardServer(int serverPort) {
        this.serverPort = serverPort;
    }

    public void runServer(){
        //创建反应器轮询组
        EventLoopGroup bossLoopGroup = new NioEventLoopGroup(1);
        EventLoopGroup workerLoopGroup = new NioEventLoopGroup();

        try {
            //1.设置反应器轮询组
            b.group(bossLoopGroup,workerLoopGroup);
            //2.设置nio类型的通道
            b.channel(NioServerSocketChannel.class);
            //2.设置监听端口
            b.localAddress(serverPort);

            //4.设置通道参数
            b.option(ChannelOption.SO_KEEPALIVE,true);
            //5.装配子通道流水线
            b.childHandler(new ChannelInitializer<SocketChannel>() {
                @Override
                protected void initChannel(SocketChannel socketChannel) throws Exception {
                    //向子通道流水线添加一个处理器
                    socketChannel.pipeline().addLast(new NettyDiscardHandler());
                }
            });

            //6.开始绑定服务器

            ChannelFuture channelFuture = b.bind().sync();
            Logger.info("服务器启动成功，监听端口："+channelFuture.channel().localAddress());

            //7.等待通道关闭的异步任务结束
            ChannelFuture closeFuture = channelFuture.channel().closeFuture();
            closeFuture.sync();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            workerLoopGroup.shutdownGracefully();
            bossLoopGroup.shutdownGracefully();
        }
    }

    public static void main(String[] args) {
        int port = NettyDemoConfig.SOCKET_SERVER_PORT;
        new NettyDiscardServer(port).runServer();
    }
}
