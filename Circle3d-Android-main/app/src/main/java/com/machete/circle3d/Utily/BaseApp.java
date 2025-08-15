package com.machete.circle3d.Utily;

import android.app.Application;

public class BaseApp extends Application {
    public static BaseApp instans;

    public void onCreate() {
        super.onCreate();
        instans = this;
    }
}
