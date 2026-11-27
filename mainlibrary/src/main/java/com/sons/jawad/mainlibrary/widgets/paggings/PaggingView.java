package com.sons.jawad.mainlibrary.widgets.paggings;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

import com.sons.jawad.mainlibrary.widgets.paggings.pod.OnPodClickListener;
import com.sons.jawad.mainlibrary.widgets.paggings.pod.PodSlider;
import com.sons.jawad.mainlibrary.R;

/**
 * Created by Adhamkh on 11/20/2017.
 */

public class PaggingView extends RelativeLayout implements OnPodClickListener {

    private String[] pods = {"1"/*, "2", "3", "4", "5"*/};
    public PodSlider pod_slider;
    private OnPodClickListener onPodClickListener;


    public void setOnPodClickListener(OnPodClickListener onPodClickListener) {
        this.onPodClickListener = onPodClickListener;
    }

    public PaggingView(Context context) {
        super(context);
    }

    public PaggingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Init(context, attrs);
    }

    public PaggingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Init(context, attrs);
    }

    public void Init(Context context, AttributeSet attrs) {
        View SecondryLayout = inflate(context, R.layout.pagging_layout, null);
        SecondryLayout.setVisibility(VISIBLE);
        this.addView(SecondryLayout, new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        pod_slider = SecondryLayout.findViewById(R.id.pod_slider);


        pod_slider.setPodClickListener(this);

//        setPods(pods);
//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                podSlider.setNumberOfPods(8);
//            }
//        }, 5000);

//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                pod_slider.setPodTexts(new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"});
//            }
//        }, 10000);
//        RubberIndicator rubber = SecondryLayout.findViewById(R.id.rubber);
//        rubber.setCount(3, 2);
    }

    public String[] getPods() {
        return pods;
    }

    public void setPods(String[] pods) {
        this.pods = pods;
        pod_slider.clearAnimation();
        pod_slider.setNumberOfPods(pods.length);
        pod_slider.setPodTexts(pods);
    }

    public void setcurrentpod(int curr) {
        pod_slider.setPodClickListener(null);
        pod_slider.clearAnimation();
        final int cnt = curr;
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                pod_slider.setCurrentlySelectedPodAndAnimate(cnt);
                invalidate();
            }
        }, 100);
        pod_slider.setPodClickListener(this);
    }

    @Override
    public void onPodClick(int position) {
        if (onPodClickListener != null)
            onPodClickListener.onPodClick(position);
    }
}
