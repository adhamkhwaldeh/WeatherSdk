package com.sons.jawad.mainlibrary.textDrawable.util;

import android.graphics.Color;
import java.util.Random;

public class ColorGenerator {
    private final int[] colors;
    private final Random random = new Random();

    public static final ColorGenerator MATERIAL = new ColorGenerator(new int[]{
        Color.rgb(0xe5, 0x73, 0x73),
        Color.rgb(0xf0, 0x62, 0x92),
        Color.rgb(0xba, 0x68, 0xc8),
        Color.rgb(0x95, 0x75, 0xcd),
        Color.rgb(0x79, 0x86, 0xcb),
        Color.rgb(0x64, 0xb5, 0xf6),
        Color.rgb(0x4f, 0xc3, 0xf7),
        Color.rgb(0x4d, 0xbd, 0x9d),
        Color.rgb(0x81, 0xc7, 0x84),
        Color.rgb(0xa1, 0x88, 0x7f),
        Color.rgb(0x90, 0xa4, 0xae)
    });

    public ColorGenerator(int[] colors) {
        this.colors = colors;
    }

    public int getRandomColor() {
        return colors[random.nextInt(colors.length)];
    }
}
