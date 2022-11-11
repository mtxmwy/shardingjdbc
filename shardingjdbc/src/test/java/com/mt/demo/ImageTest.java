package com.mt.demo;

import org.junit.Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

/**
 * @Description TODO
 */
public class ImageTest {
    @Test
    public void test() {

        String fileString = "C:\\Users\\Administrator\\Desktop\\aa.bmp";
        String ss = "C:\\Users\\Administrator\\Desktop\\ss.bmp";

        BufferedImage inputImage = null;
        // 将图像文件读出，数据保存在Byte数组
        try {
            inputImage = ImageIO.read(new File(fileString));
        } catch (IOException e1) {
            e1.printStackTrace();
        }

        changeToFourPhoto(inputImage,ss);
    }



    public static void changeToFourPhoto(BufferedImage image,String file){

        int width = image.getWidth();
        int height = image.getHeight();

        //手动设置调色板参数
        final int img_bits = 4;
        final byte[] colorTable_16 = {
                (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00,
                (byte) 0x00, (byte) 0x00, (byte) 0x80, (byte) 0x00,
                (byte) 0x00, (byte) 0x80, (byte) 0x00, (byte) 0x00,
                (byte) 0x00, (byte) 0x80, (byte) 0x80, (byte) 0x00,
                (byte) 0x80, (byte) 0x00, (byte) 0x00, (byte) 0x00,
                (byte) 0x80, (byte) 0x00, (byte) 0x80, (byte) 0x00,
                (byte) 0x80, (byte) 0x80, (byte) 0x00, (byte) 0x00,
                (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x00,
                (byte) 0xc0, (byte) 0xc0, (byte) 0xc0, (byte) 0x00,
                (byte) 0x00, (byte) 0x00, (byte) 0xff, (byte) 0x00,
                (byte) 0x00, (byte) 0xff, (byte) 0x00, (byte) 0x00,
                (byte) 0x00, (byte) 0xff, (byte) 0xff, (byte) 0x00,
                (byte) 0xff, (byte) 0x00, (byte) 0x00, (byte) 0x00,
                (byte) 0xff, (byte) 0x00, (byte) 0xff, (byte) 0x00,
                (byte) 0xff, (byte) 0xff, (byte) 0x00, (byte) 0x00,
                (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0x00
        };
        //根据交叉存取红色、绿色、蓝色和可选 alpha 分量的单个数组构造一个 IndexColorModel
        final IndexColorModel color_model = new IndexColorModel(img_bits
                , colorTable_16.length / img_bits, colorTable_16
                , 0, true);

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY, color_model);
        Graphics2D grap=img.createGraphics();
        grap.drawImage(image, 0, 0, width, height, null);
        grap.dispose();
        File newFile = new File(file);
        try {
            //写出新图
            ImageIO.write(img, "bmp", newFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
