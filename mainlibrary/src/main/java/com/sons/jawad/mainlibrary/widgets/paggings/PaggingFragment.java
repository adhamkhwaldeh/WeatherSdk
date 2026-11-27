package com.sons.jawad.mainlibrary.widgets.paggings;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.sons.jawad.mainlibrary.R;
import com.sons.jawad.mainlibrary.widgets.paggings.pod.OnPodClickListener;
/**
 * Created by Adhamkh on 12/08/2017.
 */

public class PaggingFragment extends Fragment {

    public static String PAGGES_FLAG = "PAGGES_FLAG";
    public static String CURRENT_FLAG = "CURRENT_FLAG";

    String pagges[];

    //@BindView(R.id.pageview)
    PaggingView pageview;

    public OnPageSelectListener onPageSelectListener;

    public void setOnPageSelectListener(OnPageSelectListener onPageSelectListener) {
        this.onPageSelectListener = onPageSelectListener;
    }


    public static PaggingFragment getInstance(String pages[], int current) {
        PaggingFragment fragment = new PaggingFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArray(PAGGES_FLAG, pages);
        bundle.putInt(CURRENT_FLAG, current);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.pagging_fragment_layout, container, false);
        return view;
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        pageview = view.findViewById(R.id.pageview);
        pagges = getArguments().getStringArray(PAGGES_FLAG);
        final int Current = getArguments().getInt(CURRENT_FLAG);
        pageview.setPods(pagges);
        pageview.setcurrentpod(Current);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                pageview.setcurrentpod(Current);
            }
        }, 1000);
        pageview.setOnPodClickListener(new OnPodClickListener() {
            @Override
            public void onPodClick(int position) {
                if (onPageSelectListener != null)
                    onPageSelectListener.Onselect(pagges[position], position);
            }
        });

    }


}
