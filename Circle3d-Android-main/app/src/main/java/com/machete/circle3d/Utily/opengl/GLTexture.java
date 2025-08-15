package com.machete.circle3d.Utily.opengl;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLUtils;
import javax.microedition.khronos.opengles.GL11;

public class GLTexture extends GLCache {
    protected Context mContext;
    protected int mResId;
    protected int mTexId;
    protected boolean mUseMipmap;

    public GLTexture(Context context, int i, boolean z) {
        this.mContext = context;
        this.mResId = i;
        this.mUseMipmap = z;
    }

    /* access modifiers changed from: protected */
    public boolean onGenerate(GL11 gl11) {
        Bitmap decorateBmp = BmpOper.decorateBmp(BmpOper.getBmpFromRaw(this.mContext, this.mResId));
        int[] iArr = new int[1];
        gl11.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.mTexId = i;
        if (this.mUseMipmap) {
            gl11.glBindTexture(3553, i);
            gl11.glTexParameterf(3553, 10240, 9729.0f);
            gl11.glTexParameterf(3553, 10241, 9985.0f);
            gl11.glTexParameterf(3553, 10242, 33071.0f);
            gl11.glTexParameterf(3553, 10243, 33071.0f);
            gl11.glTexParameterf(3553, 33169, 1.0f);
            GLUtils.texImage2D(3553, 0, decorateBmp, 0);
        } else {
            gl11.glBindTexture(3553, i);
            gl11.glTexParameterf(3553, 10240, 9729.0f);
            gl11.glTexParameterf(3553, 10241, 9729.0f);
            gl11.glTexParameterf(3553, 10242, 10497.0f);
            gl11.glTexParameterf(3553, 10243, 10497.0f);
            GLUtils.texImage2D(3553, 0, decorateBmp, 0);
        }
        if (decorateBmp != null) {
            decorateBmp.recycle();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean onBind() {
        this.mGL.glBindTexture(3553, this.mTexId);
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean onUnBind() {
        if (this.mGL == null) {
            return true;
        }
        this.mGL.glBindTexture(3553, 0);
        return true;
    }

    public boolean release() {
        if (this.mGL != null) {
            this.mGL.glDeleteTextures(1, new int[]{this.mTexId}, 0);
            this.mGL = null;
        }
        return true;
    }

    private void buildMipmap(GL11 gl11, Bitmap bitmap) {
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int i = 0;
        while (true) {
            if (height >= 1 || width >= 1) {
                GLUtils.texImage2D(3553, i, bitmap, 0);
                if (height != 1 && width != 1) {
                    i++;
                    height /= 2;
                    width /= 2;
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                    bitmap.recycle();
                    bitmap = createScaledBitmap;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
