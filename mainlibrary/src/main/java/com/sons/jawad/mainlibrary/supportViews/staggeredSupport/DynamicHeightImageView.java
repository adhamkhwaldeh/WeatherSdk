package com.sons.jawad.mainlibrary.supportViews.staggeredSupport;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.sons.jawad.mainlibrary.R;

import androidx.appcompat.widget.AppCompatImageView;

/**
 * Created by peter on 3/4/15.
 */
public class DynamicHeightImageView extends AppCompatImageView {

    private float whRatio = 0;

    public DynamicHeightImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Initial(context, attrs);
    }

    public DynamicHeightImageView(Context context) {
        super(context);
    }

    public void Initial(Context context, AttributeSet attrs) {
        try {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.DynamicHeightImageView, 0, 0);

            this.whRatio = a.getFloat(R.styleable.DynamicHeightImageView_Ratio, 0);

            a.recycle();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void setRatio(float ratio) {
        whRatio = ratio;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (whRatio != 0) {
            int width = getMeasuredWidth();
            int height = (int) (whRatio * width);
            setMeasuredDimension(width, height);
        }
    }

}
