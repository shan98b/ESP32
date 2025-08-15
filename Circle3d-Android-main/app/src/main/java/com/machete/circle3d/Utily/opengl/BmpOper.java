package com.machete.circle3d.Utily.opengl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.internal.view.SupportMenu;
import java.io.IOException;
import java.io.InputStream;

public class BmpOper {
    public static Bitmap getBmpFromRaw(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            return BitmapFactory.decodeStream(openRawResource);
        } finally {
            try {
                openRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static Bitmap decorateBmp(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = f / ((float) 24);
        float f3 = (float) height;
        float f4 = (f3 / ((float) 6)) / 2.0f;
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        Paint paint = new Paint();
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        paint.setStrokeWidth(0.3f);
        paint.setColor(-16776961);
        float f5 = (float) (height >> 1);
        canvas.drawLine(0.0f, f5, f, f5, paint);
        paint.setStrokeWidth(0.15f);
        paint.setColor(-1);
        int i = 0;
        while (i < 6) {
            float f6 = ((float) i) * f4;
            Canvas canvas2 = canvas;
            float f7 = f;
            int i2 = i;
            Paint paint2 = paint;
            canvas2.drawLine(0.0f, f6, f7, f6, paint2);
            float f8 = f3 - f6;
            canvas2.drawLine(0.0f, f8, f7, f8, paint2);
            i = i2 + 1;
        }
        paint.setColor(SupportMenu.CATEGORY_MASK);
        for (int i3 = 0; i3 <= 24; i3++) {
            float f9 = ((float) i3) * f2;
            canvas.drawLine(f9, 0.0f, f9, f3, paint);
        }
        return createBitmap;
    }
}
