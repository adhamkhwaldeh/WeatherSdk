package com.sons.jawad.mainlibrary.textDrawable;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;

public class TextDrawable extends ShapeDrawable {
    private final Paint textPaint;
    private final String text;
    private final int color;
    private final int shape;

    private static final int SHAPE_RECT = 1;
    private static final int SHAPE_ROUND = 2;

    private TextDrawable(Builder builder) {
        super(builder.shape);
        this.shape = builder.shapeVal;
        this.text = builder.text;
        this.color = builder.color;

        textPaint = new Paint();
        textPaint.setColor(builder.textColor);
        textPaint.setAntiAlias(true);
        textPaint.setFakeBoldText(true);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(builder.fontSize);
    }

    public static IBuilder builder() {
        return new Builder();
    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        if (text != null) {
            int x = bounds.centerX();
            int y = (int) (bounds.centerY() - ((textPaint.descent() + textPaint.ascent()) / 2));
            canvas.drawText(text, x, y, textPaint);
        }
    }

    @Override
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override
    public int getIntrinsicHeight() {
        return -1;
    }

    public interface IBuilder {
        IBuilder beginConfig();
        IBuilder endConfig();
        IBuilder round();
        IBuilder rect();
        IBuilder fontSize(int size);
        IBuilder textColor(int color);
        TextDrawable build(String text, int color);
    }

    public static class Builder implements IBuilder {
        private String text = "";
        private int color = Color.GRAY;
        private int textColor = Color.WHITE;
        private int fontSize = 30;
        private Shape shape = new RectShape();
        private int shapeVal = SHAPE_RECT;

        @Override
        public IBuilder beginConfig() { return this; }
        @Override
        public IBuilder endConfig() { return this; }
        @Override
        public IBuilder round() {
            this.shape = new OvalShape();
            this.shapeVal = SHAPE_ROUND;
            return this;
        }
        @Override
        public IBuilder rect() {
            this.shape = new RectShape();
            this.shapeVal = SHAPE_RECT;
            return this;
        }
        @Override
        public IBuilder fontSize(int size) {
            this.fontSize = size;
            return this;
        }
        @Override
        public IBuilder textColor(int color) {
            this.textColor = color;
            return this;
        }
        @Override
        public TextDrawable build(String text, int color) {
            this.text = text;
            this.color = color;
            TextDrawable drawable = new TextDrawable(this);
            drawable.getPaint().setColor(color);
            return drawable;
        }
    }
}
