package com.machete.circle3d.Utily;

import android.graphics.Bitmap;
import android.os.Binder;

public class ImageBinder extends Binder {
    private final Bitmap bitmap;

    public ImageBinder(Bitmap bitmap2) {
        this.bitmap = bitmap2;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }
}
