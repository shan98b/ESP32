package com.machete.circle3d.Utily.opengl;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Message;
import com.machete.circle3d.Constants;
import com.machete.circle3d.R;

import java.io.PrintStream;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;
import org.opencv.videoio.Videoio;

public class GLRender implements GLSurfaceView.Renderer {
    private final Bitmap mBitmap;
    Context mContext;
    Sphere mEarthSphere;
    GLTexture mEarthTex;
    /* access modifiers changed from: private */
    public float roatX = 0.0f;
    /* access modifiers changed from: private */
    public float roatY = 0.0f;

    private void printMsg(String str) {
        PrintStream printStream = System.out;
        printStream.println("GLRender--------------->" + str);
    }

    public float getRoatX() {
        return this.roatX;
    }

    public void setRoatX(float f) {
        float f2 = f % 360.0f;
        this.roatX = f2;
        this.mEarthSphere.setRoatX(f2);
    }

    public float getRoatY() {
        return this.roatY;
    }

    public void setRoatY(float f) {
        float f2 = f % 360.0f;
        this.roatY = f2;
        this.mEarthSphere.setRoatY(f2);
    }

    public void toRoatX(final float f, final float f2) {
        float f3 = f - this.roatX;
        int i = -1;
        if (f3 <= 0.0f ? f3 < -180.0f : f3 <= 180.0f) {
            i = 1;
        }
        new Handler() {
            public void handleMessage(Message message) {
                GLRender gLRender = GLRender.this;
                gLRender.setRoatX(gLRender.roatX + (f2 * ((float) message.what)));
                if (Math.abs((f - GLRender.this.roatX) % 180.0f) <= f2) {
                    GLRender.this.setRoatX(f);
                } else {
                    sendEmptyMessageDelayed(message.what, 25);
                }
            }
        }.sendEmptyMessage(i);
    }

    public void toRoatY(final float f, final float f2) {
        float f3 = f - this.roatY;
        int i = -1;
        if (f3 <= 0.0f ? f3 < -180.0f : f3 <= 180.0f) {
            i = 1;
        }
        new Handler() {
            public void handleMessage(Message message) {
                GLRender gLRender = GLRender.this;
                gLRender.setRoatY(gLRender.roatY + (f2 * ((float) message.what)));
                if (Math.abs((f - GLRender.this.roatY) % 180.0f) <= f2) {
                    GLRender.this.setRoatY(f);
                } else {
                    sendEmptyMessageDelayed(message.what, 25);
                }
            }
        }.sendEmptyMessage(i);
    }

    public GLRender(Context context, Bitmap bitmap, int i, int i2, int i3) {
        this.mContext = context;
        this.mEarthSphere = new Sphere(1.96f, 30, 30, i, i2, i3);
        this.mEarthTex = new GLTexture(context, R.raw.texture, false);
        this.mBitmap = bitmap;
    }

    public void updateTexture(int i, Bitmap bitmap) {
        GLES20.glBindTexture(3553, i);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
    }

    public void onDrawFrame(GL10 gl10) {
        gl10.glClear(16640);
        gl10.glLoadIdentity();
        gl10.glTranslatef(0.0f, 0.0f, -10.0f);
        gl10.glEnableClientState(32885);
        gl10.glEnableClientState(32884);
        gl10.glEnableClientState(32888);
        this.mEarthSphere.draw((GL11) gl10, this.mEarthTex, (GLTexture) null, 0.0f, 0.0f, this.mBitmap);
        gl10.glDisableClientState(32888);
        gl10.glDisableClientState(32884);
        gl10.glDisableClientState(32885);
    }

    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        float f = ((float) i) / ((float) i2);
        gl10.glViewport(0, 0, i, i2);
        gl10.glMatrixMode(5889);
        gl10.glLoadIdentity();
        gl10.glFrustumf(-f, f, -1.0f, 1.0f, 5.0f, 20.0f);
        gl10.glMatrixMode(5888);
        gl10.glLoadIdentity();
        Intent intent = new Intent("cn.com.SendToThreeDTextActivity");
        intent.putExtra("TYPE", "drawopenglvideoframecomplete");
        this.mContext.sendBroadcast(intent);
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        gl10.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        gl10.glShadeModel(7425);
        gl10.glDisable(2929);
        gl10.glClearDepthf(1.0f);
        gl10.glDepthFunc(Videoio.CAP_PROP_XI_LENS_FOCUS_DISTANCE);
        gl10.glHint(3152, 4354);
        gl10.glEnable(3042);
        gl10.glBlendFunc(770, 771);
        gl10.glEnable(3553);
    }
}
