package com.machete.circle3d.Utily;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ToastUtil {
    private static Toast toast;

    public static void showShort(String str) {
        Context applicationContext = BaseApp.instans.getApplicationContext();
        Intent intent = new Intent("cn.com.SendToThreeDTextActivity");
        intent.putExtra("TYPE", "Toast");
        intent.putExtra("content", "content");
        applicationContext.sendBroadcast(intent);
        Toast toast2 = toast;
        if (toast2 == null) {
            toast = Toast.makeText(applicationContext, str, 0);
        } else {
            toast2.setText(str);
        }
        toast.show();
    }

    public static void showLong(Context context, String str) {
        Toast toast2 = toast;
        if (toast2 == null) {
            toast = Toast.makeText(context, str, 1);
        } else {
            toast2.setText(str);
        }
        toast.show();
    }
}
