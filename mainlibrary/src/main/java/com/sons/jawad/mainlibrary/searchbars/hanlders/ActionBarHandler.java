package com.sons.jawad.mainlibrary.searchbars.hanlders;

import android.content.Context;

import com.sons.jawad.mainlibrary.searchbars.views.Toolbar;

public abstract class ActionBarHandler {

    protected final Context mContext;

    public ActionBarHandler(Context context) {
        mContext = context;
    }

    public abstract Toolbar build();

}
